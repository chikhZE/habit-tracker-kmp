package com.zineddine.habittracker.mainStructure.data

import com.zineddine.habittracker.config.AppConfig
import androidx.compose.runtime.Composable
import com.sun.net.httpserver.HttpServer
import com.sun.net.httpserver.HttpHandler
import com.sun.net.httpserver.HttpExchange
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.awt.Desktop
import java.net.InetSocketAddress
import java.net.URI

private var desktopCurrentUser: UserAccount? = null

actual suspend fun signInWithGooglePlatform(context: Any?): Result<UserAccount> = withContext(Dispatchers.IO) {
    val deferred = CompletableDeferred<UserAccount>()
    var server: HttpServer? = null

    try {
        server = try {
            HttpServer.create(InetSocketAddress("localhost", 8080), 0)
        } catch (_: Exception) {
            HttpServer.create(InetSocketAddress("localhost", 0), 0)
        }
        val port = server.address.port

        // Serve login HTML page
        server.createContext("/") { exchange ->
            if (exchange.requestMethod.equals("GET", ignoreCase = true)) {
                val html = getLoginHtmlPage(port)
                val bytes = html.toByteArray(Charsets.UTF_8)
                exchange.responseHeaders.add("Content-Type", "text/html; charset=utf-8")
                exchange.sendResponseHeaders(200, bytes.size.toLong())
                exchange.responseBody.use { it.write(bytes) }
            } else {
                exchange.sendResponseHeaders(405, -1)
            }
        }

        // Handle login result callback POST from web page
        server.createContext("/callback") { exchange ->
            try {
                if (exchange.requestMethod.equals("POST", ignoreCase = true)) {
                    val body = exchange.requestBody.bufferedReader(Charsets.UTF_8).use { it.readText() }
                    val userAccount = parseUserJson(body)

                    val response = "{\"status\":\"ok\"}"
                    val bytes = response.toByteArray(Charsets.UTF_8)
                    exchange.responseHeaders.add("Content-Type", "application/json")
                    exchange.sendResponseHeaders(200, bytes.size.toLong())
                    exchange.responseBody.use { it.write(bytes) }

                    deferred.complete(userAccount)
                } else {
                    exchange.sendResponseHeaders(405, -1)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                exchange.sendResponseHeaders(500, -1)
            }
        }

        server.executor = null
        server.start()

        // Open default web browser
        val url = "http://localhost:$port/"
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            Desktop.getDesktop().browse(URI(url))
        } else {
            val os = System.getProperty("os.name").lowercase()
            when {
                os.contains("win") -> Runtime.getRuntime().exec(arrayOf("rundll32", "url.dll,FileProtocolHandler", url))
                os.contains("mac") -> Runtime.getRuntime().exec(arrayOf("open", url))
                else -> Runtime.getRuntime().exec(arrayOf("xdg-open", url))
            }
        }

        // Wait up to 3 minutes for user login
        val result = withTimeoutOrNull(180_000) {
            deferred.await()
        }

        if (result != null) {
            desktopCurrentUser = result
            Result.success(result)
        } else {
            Result.failure(Exception("Sign in timed out"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    } finally {
        try {
            server?.stop(0)
        } catch (_: Exception) {}
    }
}

actual fun getCurrentUser(): UserAccount? = desktopCurrentUser

actual fun signOutFirebase() {
    desktopCurrentUser = null
}

@Composable
actual fun rememberPlatformContext(): Any? = null

private fun parseUserJson(json: String): UserAccount {
    fun extract(key: String): String? {
        val pattern = "\"$key\"\\s*:\\s*(?:\"([^\"]*)\"|null)".toRegex()
        val match = pattern.find(json) ?: return null
        val value = match.groupValues[1]
        if (value.equals("null", ignoreCase = true) || value.isBlank()) return null
        return value.replace("\\/", "/").replace("\\\"", "\"").replace("\\\\", "\\")
    }

    val uid = extract("uid") ?: throw IllegalArgumentException("Missing uid in callback payload")
    val displayName = extract("displayName")
    val email = extract("email")
    val photoUrl = extract("photoUrl")
    val idToken = extract("idToken")

    return UserAccount(
        uid = uid,
        displayName = displayName,
        email = email,
        photoUrl = photoUrl,
        idToken = idToken
    )
}

private fun getLoginHtmlPage(port: Int): String {
    return """
        <!DOCTYPE html>
        <html lang="en">
        <head>
          <meta charset="UTF-8">
          <title>Habit Tracker Login</title>
          <style>
            body { font-family: system-ui, -apple-system, sans-serif; display: flex; align-items: center; justify-content: center; height: 100vh; margin: 0; background-color: #121212; color: #ffffff; }
            .card { background-color: #1e1e1e; padding: 36px; border-radius: 16px; text-align: center; box-shadow: 0 8px 24px rgba(0,0,0,0.5); max-width: 380px; width: 100%; }
            h2 { margin-top: 0; font-size: 22px; color: #4caf50; }
            p { font-size: 14px; color: #b0b0b0; line-height: 1.5; }
            button { background-color: #4285f4; color: white; border: none; padding: 12px 24px; font-size: 15px; font-weight: 600; border-radius: 8px; cursor: pointer; transition: background 0.2s; width: 100%; margin-top: 20px; }
            button:hover { background-color: #357ae8; }
            #status { margin-top: 18px; font-size: 15px; color: #4caf50; display: none; font-weight: 500; }
            #error { margin-top: 18px; font-size: 14px; color: #ff5252; display: none; }
          </style>
          <script type="module">
            import { initializeApp } from "https://www.gstatic.com/firebasejs/10.8.0/firebase-app.js";
            import { getAuth, signInWithPopup, GoogleAuthProvider } from "https://www.gstatic.com/firebasejs/10.8.0/firebase-auth.js";

            const firebaseConfig = {
              apiKey: "${AppConfig.FIREBASE_API_KEY}",
              authDomain: "${AppConfig.FIREBASE_AUTH_DOMAIN}",
              projectId: "${AppConfig.PROJECT_ID}",
              storageBucket: "${AppConfig.FIREBASE_STORAGE_BUCKET}",
              messagingSenderId: "${AppConfig.FIREBASE_MESSAGING_SENDER_ID}",
              appId: "${AppConfig.FIREBASE_APP_ID}",
              measurementId: "${AppConfig.FIREBASE_MEASUREMENT_ID}"
            };

            const app = initializeApp(firebaseConfig);
            const auth = getAuth(app);
            const provider = new GoogleAuthProvider();

            window.doLogin = async () => {
              const statusEl = document.getElementById("status");
              const errorEl = document.getElementById("error");
              const btnEl = document.getElementById("loginBtn");

              statusEl.style.display = "none";
              errorEl.style.display = "none";
              btnEl.disabled = true;
              btnEl.innerText = "Signing in...";

              try {
                const result = await signInWithPopup(auth, provider);
                const user = result.user;
                const idToken = await user.getIdToken();

                await fetch('http://localhost:$port/callback', {
                  method: 'POST',
                  headers: { 'Content-Type': 'application/json' },
                  body: JSON.stringify({
                    uid: user.uid,
                    displayName: user.displayName,
                    email: user.email,
                    photoUrl: user.photoURL,
                    idToken: idToken
                  })
                });

                statusEl.innerText = "Login successful! You can return to Habit Tracker.";
                statusEl.style.display = "block";
                btnEl.style.display = "none";
              } catch (err) {
                errorEl.innerText = err.message || "Sign in failed.";
                errorEl.style.display = "block";
                btnEl.disabled = false;
                btnEl.innerText = "Sign in with Google";
              }
            };

            window.addEventListener("DOMContentLoaded", () => {
              window.doLogin();
            });
          </script>
        </head>
        <body>
          <div class="card">
            <h2>Habit Tracker</h2>
            <p>Sign in with your Google account to back up and sync your habits.</p>
            <button id="loginBtn" onclick="window.doLogin()">Sign in with Google</button>
            <div id="status"></div>
            <div id="error"></div>
          </div>
        </body>
        </html>
    """.trimIndent()
}
