// Project-level build.gradle.kts

// Project-level build.gradle.kts
// Top-level build.gradle.kts
// build.gradle.kts (Project-level)
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal() // Kotlin Compose plugin ke liye zaruri
    }
    plugins {
        id("com.android.application") version "8.5.2"
        id("org.jetbrains.kotlin.android") version "1.9.24"
        id("com.google.devtools.ksp") version "1.9.24-1.0.20"
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "LoginApp"
include(":app")
