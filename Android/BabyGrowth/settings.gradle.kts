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

rootProject.name = "BabyGrowth"
include(
    ":app",
    ":core:model",
    ":core:data",
    ":core:ui",
    ":feature:child",
    ":feature:measurement",
    ":feature:export",
    ":feature:settings",
    ":lms",
    ":test",
    ":ui-test",
    ":benchmark"
)
