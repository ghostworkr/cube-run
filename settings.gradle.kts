pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "cube-rush"
include(":app")
include(":bot")
project(":bot").projectDir = file("tools/bot")
