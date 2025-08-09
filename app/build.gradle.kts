plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.devtools.ksp)
    alias(libs.plugins.hiltAndroid)
    alias(libs.plugins.kotlin.parcelize)
}

android {
    namespace = "com.example.simplesampleapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.simplesampleapp"
        minSdk = 28
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "com.hilt.CustomHiltTestRunner"

        android.buildFeatures.buildConfig = true
        // 1) go to the newsapi.org site and register for an API key
        // 2) add it to the key API_KEY in gradle.properties
        // 3) make sure gradle.properties is in the .gitignore
        buildConfigField("String", "API_KEY", project.findProperty("API_KEY") as String)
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
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            merges += "META-INF/LICENSE.md"
            merges += "META-INF/LICENSE-notice.md"
        }
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Retrofit2
    // https://mvnrepository.com/artifact/com.squareup.retrofit2/retrofit
    implementation(libs.retrofit2)
    implementation(libs.retrofit2.gson)

    // Dagger/Hilt: dependency injection (annotation processor based)
    // https://developer.android.com/training/dependency-injection/hilt-android
    implementation(libs.hilt.android)
    implementation(libs.androidx.hilt.navigation.compose)
    testImplementation(libs.hilt.testing)
    ksp(libs.hilt.compiler)

    // Glide: image loading
    // https://bumptech.github.io/glide/int/compose.html
    implementation(libs.glide)
    implementation(libs.glide.compose)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Coroutines testing deps
    testImplementation(libs.kotlinx.coroutines.test)

    // mockk for local unit tests
    testImplementation(libs.mockk.android)
    testImplementation(libs.mockk.agent)

    // mockk for instrumented tests (on device/emulator)
    androidTestImplementation(libs.mockk.android)
    androidTestImplementation(libs.mockk.agent)

    // Additional assertions
    testImplementation(libs.assertj.core)
    androidTestImplementation(libs.assertj.core)

    // Hilt testing dependencies
    androidTestImplementation(libs.hilt.testing)
    kspAndroidTest(libs.hilt.testing)

    // Test androidx navigation
    androidTestImplementation(libs.androidx.hilt.navigation.compose)
}