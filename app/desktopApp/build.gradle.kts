import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(project(":app:shared"))

    implementation(compose.desktop.currentOs)
    implementation(libs.androidx.room.runtime.jvm)
    implementation(libs.kotlinx.coroutinesSwing)
    implementation(libs.koin.core)

    implementation(libs.compose.uiToolingPreview)
}

compose.desktop {
    application {
        mainClass = "com.zineddine.habittracker.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Msi, TargetFormat.Exe)
            packageName = "HabitTracker"
            packageVersion = "1.0.42"
            description = "Cross-platform Habit Tracker with offline Room storage"
            vendor = "HabitTracker"
            copyright = "Copyright © 2026"
            modules(
                "jdk.httpserver",
                "java.desktop",
                "java.logging",
                "java.net.http",
                "java.sql",
                "java.naming",
                "java.management",
                "java.instrument"
            )
            windows {
                shortcut = true
                menuGroup = "HabitTracker"
                upgradeUuid = "8F4E2A10-6C3B-4D9E-9A11-5520B1C7E801"
            }
        }
    }
}
