plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    // تأكد أن هذا الـ namespace يطابق ما هو موجود في ملف AndroidManifest.xml
    namespace = "com.example.dalel"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        // تحديث إلى 17 ليتوافق مع Gradle 8.11.1
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        applicationId = "com.example.dalel"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}

// إضافة المستودعات هنا كحل احتياطي إذا لم تكن موجودة في settings.gradle
allprojects {
    repositories {
        google()
        mavenCentral()
        // السيرفر البديل لتجاوز الحجب في اليمن وسرعة التحميل
        maven { url = uri("https://storage.flutter-io.cn/download.flutter.io") }
    }
}