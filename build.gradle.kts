plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
    id("kotlinx-serialization")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.localmusicplayer"
    compileSdk = Versions.compileSdk

    defaultConfig {
        applicationId = "com.localmusicplayer"
        minSdk = Versions.minSdk
        targetSdk = Versions.targetSdk
        versionCode = Versions.versionCode
        versionName = Versions.versionName

        testInstrumentationRunner = "com.localmusicplayer.CustomTestRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
        
        // 支持多语言
        resourceConfigurations.addAll(listOf("en", "zh", "zh-rCN", "zh-rTW"))
        
        // 启用向量绘图
        vectorDrawables.useSupportLibrary = true
        
        // 构建配置字段
        buildConfigField("String", "APP_NAME", "\"Local Music Player\"")
        buildConfigField("String", "WEBDAV_SCHEMA_VERSION", "\"1.0\"")
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-DEBUG"
            isDebuggable = true
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("debug")
        }
        
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // 发布签名配置应在环境变量中设置
            // signingConfig = signingConfigs.getByName("release")
        }
    }
    
    // 构建变体配置
    flavorDimensions += "environment"
    productFlavors {
        create("development") {
            dimension = "environment"
            applicationIdSuffix = ".dev"
            versionNameSuffix = "-DEV"
            buildConfigField("boolean", "IS_DEVELOPMENT", "true")
        }
        
        create("production") {
            dimension = "environment"
            buildConfigField("boolean", "IS_DEVELOPMENT", "false")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }
    
    kotlinOptions {
        jvmTarget = "17"
        freeCompilerArgs = listOf(
            "-opt-in=kotlin.RequiresOptIn",
            "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi",
            "-opt-in=kotlinx.coroutines.FlowPreview",
            "-opt-in=androidx.compose.animation.ExperimentalAnimationApi",
            "-opt-in=androidx.compose.foundation.ExperimentalFoundationApi",
            "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api",
            "-opt-in=androidx.compose.ui.ExperimentalComposeUiApi",
            "-Xcontext-receivers"
        )
    }
    
    buildFeatures {
        compose = true
        buildConfig = true
    }
    
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.4"
    }
    
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/gradle/incremental.annotation.processors"
            excludes += "META-INF/LICENSE.md"
            excludes += "META-INF/LICENSE-notice.md"
        }
    }
    
    // 实验性功能
    buildFeatures {
        viewBinding = true
        dataBinding = true
    }
    
    // 命名空间
    androidResources {
        generateLocaleConfig = true
    }
}

dependencies {
    // AndroidX Core
    implementation(Libraries.coreKtx)
    implementation(Libraries.lifecycleRuntime)
    implementation(Libraries.lifecycleViewModel)
    implementation(Libraries.lifecycleViewModelCompose)
    implementation(Libraries.activityCompose)
    
    // Compose
    implementation(platform(Libraries.composeBom))
    implementation(Libraries.composeUi)
    implementation(Libraries.composeGraphics)
    implementation(Libraries.composeUiTooling)
    implementation(Libraries.composeUiToolingPreview)
    implementation(Libraries.composeMaterial3)
    implementation(Libraries.composeMaterialIcons)
    implementation(Libraries.composeNavigation)
    
    // Room
    implementation(Libraries.roomRuntime)
    implementation(Libraries.roomKtx)
    ksp(Libraries.roomCompiler)
    
    // DataStore
    implementation(Libraries.datastore)
    
    // Media
    implementation(Libraries.media3)
    implementation(Libraries.media3Ui)
    implementation(Libraries.media3Session)
    
    // Google
    implementation(Libraries.material3)
    implementation(Libraries.hiltAndroid)
    kapt(Libraries.hiltCompiler)
    implementation(Libraries.hiltNavigationCompose)
    
    // Network
    implementation(Libraries.retrofit)
    implementation(Libraries.retrofitSerialization)
    implementation(Libraries.okhttp)
    implementation(Libraries.okhttpLogging)
    implementation(Libraries.serialization)
    implementation(Libraries.webdav)
    
    // Image Loading
    implementation(Libraries.coil)
    
    // Logging
    implementation(Libraries.timber)
    
    // Testing
    testImplementation(Libraries.junit)
    testImplementation(Libraries.mockk)
    testImplementation(Libraries.coroutinesTest)
    testImplementation(Libraries.roomTest)
    androidTestImplementation(Libraries.testExt)
    androidTestImplementation(Libraries.espresso)
    androidTestImplementation(Libraries.composeTest)
    androidTestImplementation(Libraries.mockkAndroid)
    androidTestImplementation(Libraries.hiltAndroid)
    kaptAndroidTest(Libraries.hiltCompiler)
    
    // Java 8+ API 反糖化支持
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.3")
    
    // 本地测试运行器
    androidTestImplementation("androidx.test:runner:1.5.2")
}

// 允许引用生成代码
kapt {
    correctErrorTypes = true
}