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
        maven(url = "https://jitpack.io")
    }
    
    // 版本目录，用于统一管理依赖版本
    versionCatalogs {
        create("libs") {
            // AndroidX
            version("core-ktx", Versions.coreKtx)
            version("lifecycle", Versions.lifecycle)
            version("activity-compose", Versions.activityCompose)
            version("compose-bom", Versions.composeBom)
            version("navigation", Versions.navigation)
            version("room", Versions.room)
            version("datastore", Versions.datastore)
            version("media3", Versions.media3)
            
            // Google
            version("material3", Versions.material3)
            version("hilt", Versions.hilt)
            
            // Network
            version("retrofit", Versions.retrofit)
            version("okhttp", Versions.okhttp)
            
            // Testing
            version("junit", Versions.junit)
            version("test-ext", Versions.testExt)
            version("espresso", Versions.espresso)
        }
    }
}

rootProject.name = "LocalMusicPlayer"
include(":app")