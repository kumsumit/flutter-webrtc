import org.jetbrains.kotlin.gradle.dsl.JvmTarget

group = "com.cloudwebrtc.webrtc"
version = "1.0-SNAPSHOT"

plugins {
    id("com.android.library")
}

rootProject.allprojects {
    repositories {
        google()
        mavenCentral()
        maven(url = "https://jitpack.io")
    }
}

android {
    namespace = "com.cloudwebrtc.webrtc"
    compileSdk = 37

    defaultConfig {
        minSdk = 21
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("proguard-rules.pro")
    }

    lint {
        disable += "InvalidPackage"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21

    }
}

// AGP 9 provides Kotlin support directly; do not apply kotlin-android.
kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_21
    }
}

dependencies {
    implementation("io.github.webrtc-sdk:android:144.7559.14")
    implementation("com.github.davidliu:audioswitch:70efa204dda4f468f989b4b3e1b5ecb6ffe56ceb")
    implementation("androidx.annotation:annotation:1.10.0")
    testImplementation("junit:junit:4.13.2")
}
