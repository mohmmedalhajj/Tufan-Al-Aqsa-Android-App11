plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("io.github.takahirom.roborazzi") version "1.10.1"
}

android {
    namespace = "com.example"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.aistudio.tofanqat.nxzwmb"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.8"
    }
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")
    implementation("androidx.activity:activity-compose:1.8.2")

    // Jetpack Compose
    implementation("androidx.compose.ui:ui:1.6.1")
    implementation("androidx.compose.ui:ui-graphics:1.6.1")
    implementation("androidx.compose.ui:ui-tooling-preview:1.6.1")
    implementation("androidx.compose.material3:material3:1.2.0")
    implementation("androidx.compose.material:material-icons-extended:1.6.1")

    // Navigation
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")

    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    // Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.robolectric:robolectric:4.11.1")
    testImplementation("androidx.test:core-ktx:1.5.0")
    testImplementation("androidx.test.ext:junit-ktx:1.1.5")
    testImplementation("androidx.compose.ui:ui-test-junit4:1.6.1")
    testImplementation("io.github.takahirom.roborazzi:roborazzi:1.10.1")
    testImplementation("io.github.takahirom.roborazzi:roborazzi-compose:1.10.1")
    testImplementation("io.github.takahirom.roborazzi:roborazzi-junit-rule:1.10.1")
    debugImplementation("androidx.compose.ui:ui-test-manifest:1.6.1")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}

tasks.register("copyApkToDestinations") {
    doLast {
        val srcFile = file("build/outputs/apk/debug/app-debug.apk")
        if (srcFile.exists()) {
            val dest1 = file("${rootDir}/وكالة_عاهد_الصبري.apk")
            val dest2Dir = file("${rootDir}/.build-outputs")
            val dest2 = file("${rootDir}/.build-outputs/app-debug.apk")
            val dest3Dir = file("${rootDir}/build-outputs")
            val dest3 = file("${rootDir}/build-outputs/app-debug.apk")
            val dest4 = file("${rootDir}/build-outputs/وكالة_عاهد_الصبري.apk")
            
            if (!dest2Dir.exists()) {
                dest2Dir.mkdirs()
            }
            if (!dest3Dir.exists()) {
                dest3Dir.mkdirs()
            }
            
            srcFile.copyTo(dest1, overwrite = true)
            srcFile.copyTo(dest2, overwrite = true)
            srcFile.copyTo(dest3, overwrite = true)
            srcFile.copyTo(dest4, overwrite = true)
            println("APK successfully copied to root, .build-outputs, and build-outputs destinations.")
        } else {
            println("Source APK not found at: ${srcFile.absolutePath}")
        }
    }
}

tasks.configureEach {
    if (this.name == "assembleDebug") {
        this.finalizedBy("copyApkToDestinations")
    }
}

