package com.zineddine.habittracker.mainStructure.data

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.CustomCredential
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

import com.zineddine.habittracker.config.AppConfig

private fun Context.findActivity(): Activity? {
    var context = this
    while (context is ContextWrapper) {
        if (context is Activity) return context
        context = context.baseContext
    }
    return null
}

actual suspend fun signInWithGooglePlatform(context: Any?): Result<UserAccount> {
    val activity = (context as? Context)?.findActivity()
        ?: return Result.failure(IllegalArgumentException("Activity context is required for Google Sign-In on Android"))

    return try {
        val credentialManager = CredentialManager.create(activity)

        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(AppConfig.SERVER_CLIENT_ID)
            .setAutoSelectEnabled(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        val result = credentialManager.getCredential(activity, request)
        val credential = result.credential

        if (credential is CustomCredential &&
            credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
        ) {
            val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
            val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
            val authResult = FirebaseAuth.getInstance().signInWithCredential(firebaseCredential).await()
            val user = authResult.user
                ?: return Result.failure(IllegalStateException("Missing Firebase User"))

                val syncClient = CloudSyncClient()
                syncClient.ensureUserProfile(user.uid, user.email ?: googleIdTokenCredential.id, googleIdTokenCredential.idToken)


            val photoUrl = user.photoUrl?.toString()
                ?: googleIdTokenCredential.profilePictureUri?.toString()

            val userAccount = UserAccount(
                uid = user.uid,
                displayName = user.displayName ?: googleIdTokenCredential.displayName ?: googleIdTokenCredential.givenName,
                email = user.email ?: googleIdTokenCredential.id,
                photoUrl = photoUrl,
                idToken = googleIdTokenCredential.idToken
            )
            Result.success(userAccount)
        } else {
            Result.failure(IllegalStateException("Unexpected credential type: ${credential.type}"))
        }
    } catch (e: GetCredentialCancellationException) {
        Result.failure(Exception("Sign-in cancelled"))
    } catch (e: GoogleIdTokenParsingException) {
        Result.failure(e)
    } catch (e: Exception) {
        Result.failure(e)
    }
}

actual fun getCurrentUser(): UserAccount? {
    val user = FirebaseAuth.getInstance().currentUser ?: return null
    return UserAccount(
        uid = user.uid,
        displayName = user.displayName,
        email = user.email,
        photoUrl = user.photoUrl?.toString()
    )
}

actual fun signOutFirebase() {
    FirebaseAuth.getInstance().signOut()
}

@Composable
actual fun rememberPlatformContext(): Any? = LocalContext.current
