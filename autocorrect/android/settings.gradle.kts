pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "AutoCorrectAndroid"
include(":autocorrect")
include(":llama-kt")
project(":llama-kt").projectDir = file("llama.kt/llama-kt")
