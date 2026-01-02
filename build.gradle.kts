import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("com.android.application") version "8.1.0" apply false
    id("com.android.library") version "8.1.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
    id("org.jetbrains.kotlin.kapt") version "1.9.0" apply false
    id("com.google.dagger.hilt.android") version "2.48" apply false
    id("com.google.gms.google-services") version "4.3.15" apply false
    id("com.google.firebase.crashlytics") version "2.9.9" apply false
    id("com.google.firebase.firebase-perf") version "1.4.2" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.0" apply false
    id("com.diffplug.spotless") version "6.19.0" apply false
    id("com.github.ben-manes.versions") version "0.47.0" apply false
}

buildscript {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    
    dependencies {
        classpath("com.android.tools.build:gradle:8.1.0")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.0")
        classpath("com.google.dagger:hilt-android-gradle-plugin:2.48")
        classpath("com.google.gms:google-services:4.3.15")
        classpath("com.google.firebase:firebase-crashlytics-gradle:2.9.9")
        classpath("com.google.firebase:firebase-perf-gradle:1.4.2")
        classpath("androidx.navigation:navigation-safe-args-gradle-plugin:2.7.0")
        classpath("com.diffplug.spotless:spotless-plugin-gradle:6.19.0")
        classpath("com.github.ben-manes:gradle-versions-plugin:0.47.0")
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
        maven { url = uri("https://oss.sonatype.org/content/repositories/snapshots") }
    }
    
    tasks.withType<KotlinCompile> {
        kotlinOptions {
            jvmTarget = JavaVersion.VERSION_17.toString()
            freeCompilerArgs = listOf(
                "-opt-in=kotlin.RequiresOptIn",
                "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi",
                "-opt-in=kotlinx.coroutines.FlowPreview",
                "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api",
                "-opt-in=androidx.compose.foundation.ExperimentalFoundationApi",
                "-opt-in=androidx.compose.animation.ExperimentalAnimationApi"
            )
        }
    }
    
    // 配置所有模块的通用设置
    afterEvaluate {
        if (plugins.hasPlugin("com.android.application") || plugins.hasPlugin("com.android.library")) {
            configure<com.android.build.gradle.BaseExtension> {
                compileSdkVersion(34)
                
                defaultConfig {
                    minSdk = 21
                    targetSdk = 34
                    
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                    
                    vectorDrawables {
                        useSupportLibrary = true
                    }
                }
                
                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                    isCoreLibraryDesugaringEnabled = true
                }
                
                buildTypes {
                    getByName("debug") {
                        isMinifyEnabled = false
                        isShrinkResources = false
                        proguardFiles(
                            getDefaultProguardFile("proguard-android-optimize.txt"),
                            "proguard-rules.pro"
                        )
                        isDebuggable = true
                        isTestCoverageEnabled = true
                    }
                    
                    getByName("release") {
                        isMinifyEnabled = true
                        isShrinkResources = true
                        proguardFiles(
                            getDefaultProguardFile("proguard-android-optimize.txt"),
                            "proguard-rules.pro"
                        )
                        isDebuggable = false
                        isTestCoverageEnabled = false
                    }
                }
                
                buildFeatures {
                    viewBinding = true
                    buildConfig = true
                    compose = true
                }
                
                composeOptions {
                    kotlinCompilerExtensionVersion = "1.5.1"
                }
                
                packaging {
                    resources {
                        excludes += "/META-INF/{AL2.0,LGPL2.1}"
                        excludes += "/META-INF/*.kotlin_module"
                        excludes += "/META-INF/*.version"
                        excludes += "/META-INF/services/*"
                        excludes += "**/*.proto"
                        excludes += "**/*.version"
                    }
                }
                
                testOptions {
                    unitTests {
                        isIncludeAndroidResources = true
                        isReturnDefaultValues = true
                    }
                }
                
                lint {
                    abortOnError = true
                    warningsAsErrors = true
                    checkDependencies = true
                    disable += listOf(
                        "ObsoleteLintCustomCheck",
                        "GradleDependency",
                        "UnusedResources"
                    )
                }
            }
        }
    }
}

tasks {
    register("clean", Delete::class) {
        delete(rootProject.buildDir)
    }
    
    register("checkCodeStyle") {
        dependsOn("spotlessCheck")
    }
    
    register("formatCode") {
        dependsOn("spotlessApply")
    }
}

// 应用代码质量插件
apply(plugin = "com.diffplug.spotless")
apply(plugin = "com.github.ben-manes.versions")

spotless {
    kotlin {
        target("**/*.kt")
        targetExclude("**/build/**", "**/.gradle/**")
        
        ktlint("0.48.2")
            .editorConfigOverride(
                mapOf(
                    "indent_size" to "4",
                    "continuation_indent_size" to "4",
                    "max_line_length" to "120",
                    "disabled_rules" to "no-wildcard-imports"
                )
            )
        
        licenseHeader(
            """|/*
               | * Copyright (c) ${'$'}YEAR Local Music Player. All rights reserved.
               | */
               |
               |""".trimMargin()
        )
        
        trimTrailingWhitespace()
        endWithNewline()
    }
    
    kotlinGradle {
        target("**/*.gradle.kts")
        targetExclude("**/build/**", "**/.gradle/**")
        
        ktlint("0.48.2")
        
        trimTrailingWhitespace()
        endWithNewline()
    }
    
    format("xml") {
        target("**/*.xml")
        targetExclude("**/build/**", "**/.gradle/**")
        
        trimTrailingWhitespace()
        endWithNewline()
        indentWithSpaces(4)
    }
}

// 依赖版本管理
dependencyUpdates {
    checkForGradleUpdate = true
    outputDir = "build/dependencyUpdates"
    reportfileName = "report"
    
    rejectVersionIf {
        isNonStable(candidate.version) && !isNonStable(currentVersion)
    }
}

fun isNonStable(version: String): Boolean {
    val stableKeyword = listOf("RELEASE", "FINAL", "GA").any { version.uppercase().contains(it) }
    val regex = "^[0-9,.v-]+(-r)?$".toRegex()
    val isStable = stableKeyword || regex.matches(version)
    return !isStable
}

// 性能监控
buildScan {
    termsOfServiceUrl = "https://gradle.com/terms-of-service"
    termsOfServiceAgree = "yes"
    
    publishAlways()
    
    tag(if (System.getenv("CI").isNullOrEmpty()) "local" else "ci")
    tag(System.getProperty("os.name"))
}

// 自定义任务
tasks.register("generateVersionFile") {
    doLast {
        val versionFile = file("$projectDir/version.properties")
        val versionCode = System.getenv("VERSION_CODE") ?: "1"
        val versionName = System.getenv("VERSION_NAME") ?: "1.0.0"
        val buildTime = System.currentTimeMillis()
        
        versionFile.writeText(
            """
            |versionCode=$versionCode
            |versionName=$versionName
            |buildTime=$buildTime
            |gitSha=${'$'}{System.getenv("GIT_SHA") ?: ""}
            |buildType=${'$'}{System.getenv("BUILD_TYPE") ?: "debug"}
            """.trimMargin()
        )
    }
}

tasks.register("checkDependencies") {
    doLast {
        val dependencies = mutableSetOf<String>()
        
        allprojects {
            configurations.forEach { configuration ->
                configuration.dependencies.forEach { dependency ->
                    dependencies.add("${dependency.group}:${dependency.name}:${dependency.version}")
                }
            }
        }
        
        println("Total dependencies: ${dependencies.size}")
        dependencies.sorted().forEach { println(it) }
    }
}