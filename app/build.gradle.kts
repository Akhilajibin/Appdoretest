//
//
//plugins {
//    alias(libs.plugins.android.application)
//    alias(libs.plugins.kotlin.android)
//    alias(libs.plugins.kotlin.compose)
//    alias(libs.plugins.hilt.android) // ✅ now it will resolve
//    id("org.jetbrains.kotlin.kapt")
//}
//
//android {
//    namespace = "com.example.flagquiz"
//    compileSdk = 34
//
//    defaultConfig {
//        applicationId = "com.example.flagquiz"
//        minSdk = 24
//        targetSdk = 34
//        versionCode = 1
//        versionName = "1.0"
//
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//        vectorDrawables {  // Add this for Compose
//            useSupportLibrary = true
//        }
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_11
//        targetCompatibility = JavaVersion.VERSION_11
//    }
//    kotlinOptions {
//        jvmTarget = "11"
//    }
//    buildFeatures {
//        compose = true
//    }
//    composeOptions {
//        kotlinCompilerExtensionVersion = "1.5.8"  // Add this
//    }
//
//    packaging {  // Add this section
//        resources {
//            excludes += "/META-INF/{AL2.0,LGPL2.1}"
//        }
//    }
//}
//
//dependencies {
////
////    implementation(libs.androidx.core.ktx)
////    implementation(libs.androidx.lifecycle.runtime.ktx)
////    implementation(libs.androidx.activity.compose)
////    implementation(platform(libs.androidx.compose.bom))
////    implementation(libs.androidx.ui)
////    implementation(libs.androidx.ui.graphics)
////    implementation(libs.androidx.ui.tooling.preview)
////    implementation(libs.androidx.material3)
////    implementation(libs.material3)
////    implementation(libs.androidx.lifecycle.viewmodel.ktx)
////    implementation(libs.androidx.runtime)
////    implementation(libs.androidx.foundation.layout)
////    testImplementation(libs.junit)
////    androidTestImplementation(libs.androidx.junit)
////    androidTestImplementation(libs.androidx.espresso.core)
////    androidTestImplementation(platform(libs.androidx.compose.bom))
////    androidTestImplementation(libs.androidx.ui.test.junit4)
////    debugImplementation(libs.androidx.ui.tooling)
////    debugImplementation(libs.androidx.ui.test.manifest)
////    implementation("androidx.compose.material3:material3")
////    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
////    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
////    implementation("androidx.navigation:navigation-compose:2.7.6")
////
////    // Coil for image loading
////    implementation("io.coil-kt:coil-compose:2.5.0")
////
////    // Gson for JSON parsing
////    implementation("com.google.code.gson:gson:2.10.1")
////
////    // DataStore for local storage
////    implementation("androidx.datastore:datastore-preferences:1.0.0")
////    implementation("androidx.datastore:datastore-preferences:1.0.0")
////
////    // Hilt for dependency injection
////    implementation("com.google.dagger:hilt-android:2.48")
////    kapt("com.google.dagger:hilt-android-compiler:2.48")
////    implementation("androidx.hilt:hilt-navigation-compose:1.1.0")
//
//    // Core Android
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.lifecycle.runtime.ktx)
//    implementation(libs.androidx.activity.compose)
//
//    // Compose BOM
//    implementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.ui)
//    implementation(libs.androidx.ui.graphics)
//    implementation(libs.androidx.ui.tooling.preview)
//    implementation(libs.androidx.material3)
//
//    // Navigation
//    implementation("androidx.navigation:navigation-compose:2.7.6")
//
//    // Lifecycle
//    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
//    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")
//
//    // Coil for image loading
//    implementation("io.coil-kt:coil-compose:2.5.0")
//
//    // Gson for JSON parsing
//    implementation("com.google.code.gson:gson:2.10.1")
//
//    // DataStore for local storage
//    implementation("androidx.datastore:datastore-preferences:1.0.0")
//
//    // Hilt for dependency injection
//    implementation("com.google.dagger:hilt-android:2.57.1")
//    kapt("com.google.dagger:hilt-android-compiler:2.48")
//    implementation("androidx.hilt:hilt-navigation-compose:1.1.0")
//
//    // Testing
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
//    androidTestImplementation(platform(libs.androidx.compose.bom))
//    androidTestImplementation(libs.androidx.ui.test.junit4)
//    debugImplementation(libs.androidx.ui.tooling)
//    debugImplementation(libs.androidx.ui.test.manifest)
//
//}
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.kotlin.kapt)
    // Remove kotlin-compose plugin
}

android {
    namespace = "com.example.flagquiz"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.flagquiz"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.8"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Core Android
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    // Compose BOM
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    //implementation(libs.androidx.material3)

    // Navigation
    implementation(libs.navigation.compose)

    // Lifecycle
    implementation(libs.lifecycle.viewmodel.compose)

    // Additional dependencies
    implementation(libs.coil.compose)
    implementation(libs.gson)
    implementation(libs.datastore.preferences)

    // Hilt - FIXED: Use the correct compiler reference
    implementation(libs.hilt.android)
    implementation(libs.androidx.material3.android)
    implementation(libs.firebase.crashlytics.buildtools)
    kapt(libs.hilt.android.compiler)  // Use the version catalog reference
    implementation(libs.hilt.navigation.compose)
    
        implementation("io.coil-kt:coil-compose:2.4.0")

// Coil SVG support
    implementation("io.coil-kt:coil-svg:2.5.0")


    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}