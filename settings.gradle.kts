@file:Suppress("UnstableApiUsage")

include(":app:seccion_2_6_navegacion")


pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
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

rootProject.name = "Mi_Proyecto"
include(":app")
include(":app:contenedores")
include(":app:demo_textview")
include(":app:proyectout2clase")
include(":app:formularios")
include(":app:formulario_2")
include(":app:ut2_tarea01")
include(":app:listatareas")
