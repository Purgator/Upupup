import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "fr.arichard.upupup"
    // 36 for the Android 16 Live Updates APIs (promoted ongoing notifications).
    compileSdk = 36

    defaultConfig {
        applicationId = "fr.arichard.upupup"
        minSdk = 26
        targetSdk = 34
        versionCode = 20
        versionName = "1.19"
    }

    // Optional release signing: reads keystore.properties at the repo root when present.
    val keystoreProps = rootProject.file("keystore.properties")
    if (keystoreProps.isFile) {
        val props = Properties().apply { keystoreProps.inputStream().use { load(it) } }
        signingConfigs {
            create("release") {
                storeFile = rootProject.file(props.getProperty("storeFile").removePrefix("../"))
                storePassword = props.getProperty("storePassword")
                keyAlias = props.getProperty("keyAlias")
                keyPassword = props.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            // R8 drops the unused parts of AppCompat/Material/Kotlin (most of the APK) and
            // the resources only they referenced. Names are kept (see proguard-rules.pro).
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.findByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    // The app is translated in English and French only: drop the libraries' other
    // translations, which would only ever show up as stray words in an English UI.
    androidResources {
        localeFilters += listOf("en", "fr")
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // 1.17+: NotificationCompat support for Live Updates (setRequestPromotedOngoing).
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    testImplementation("junit:junit:4.13.2")
    // Real org.json implementation for unit tests (the android.jar one is stubbed).
    testImplementation("org.json:json:20240303")
}
