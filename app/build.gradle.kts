plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.cse489assignment2"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.cse489assignment2"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true   // Jetpack ViewBinding - no findViewById needed
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")   // NavigationView / DrawerLayout styling
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.fragment:fragment-ktx:1.8.1")          // Jetpack Fragment KTX
    implementation("androidx.drawerlayout:drawerlayout:1.2.0")

    // Image loading library used for "load image from internet" requirement
    implementation("com.github.bumptech.glide:glide:4.16.0")
}
