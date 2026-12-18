import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

val khoaProps = Properties()
val khoaFile = rootProject.file("keystore.properties")
if (khoaFile.exists()) {
    FileInputStream(khoaFile).use { khoaProps.load(it) }
}

android {
    namespace = "vn.edu.vhu.ltdd.a14"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "vn.edu.vhu.ltdd.a14"
        minSdk = 24
        targetSdk = 37
        versionCode = 2
        versionName = "1.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            if (khoaFile.exists()) {
                storeFile = rootProject.file(khoaProps.getProperty("storeFile"))
                storePassword = khoaProps.getProperty("storePassword")
                keyAlias = khoaProps.getProperty("keyAlias")
                keyPassword = khoaProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
            isMinifyEnabled = false
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (khoaFile.exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation(libs.recyclerview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}
