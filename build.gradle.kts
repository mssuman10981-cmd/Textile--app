plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.example.textileconverter"   // change to your own package
    compileSdk = 35
    defaultConfig {
        applicationId = "com.example.textileconverter"  // change before publishing
        minSdk = 26
        targetSdk = 35   // raise if Play Console requires a newer level
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes { release { isMinifyEnabled = true } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation("androidx.core:core-ktx:1.13.1") }
