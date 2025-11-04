plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.xsoin.babygrowth.test"
    compileSdk = 35

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":lms"))
    implementation(libs.junit)
    implementation(libs.coroutines.test)
    implementation(libs.turbine)
    implementation(libs.mockk)
    implementation(libs.kotlinx.serialization.json)
}
