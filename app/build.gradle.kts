plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.apptareas"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.apptareas"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
}

dependencies {
    // UI básicos
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Fragmentos
    implementation("androidx.fragment:fragment:1.6.2")

    // RecyclerView (para listas de tareas en el LeftFragment)
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Test
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
