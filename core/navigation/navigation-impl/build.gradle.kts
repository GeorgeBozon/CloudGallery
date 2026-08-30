plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "ru.khubulty.navigationImpl"

    buildFeatures {
        compose = true
    }

    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 24

    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    implementation(projects.core.navigation.navigationApi)
    implementation(projects.features.login.loginApi)
    implementation(libs.androidx.core.ktx)

    //navigation
    implementation(libs.navigation.compose.runtime)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)

    //compose


    //hilt
    implementation(libs.hilt)
    ksp(libs.hilt.compiler)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
}