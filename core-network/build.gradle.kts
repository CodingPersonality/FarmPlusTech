plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.detekt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.patel.farmplustech.core.network"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    jvmToolchain(21)
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

detekt {
    buildUponDefaultConfig = true
    allRules = false
    config.setFrom(files("$rootDir/detekt.yml"))
}

dependencies {
    // Retrofit & OkHttp
    api(libs.retrofit)
    api(libs.retrofit.converter.kotlinx.serialization)
    api(libs.okhttp)
    api(libs.okhttp.logging.interceptor)
    debugApi(libs.chucker.debug)
    releaseApi(libs.chucker.release)

    // Serialization
    api(libs.kotlinx.serialization.json)

    // Hilt
    api(libs.hilt.android)
    ksp(libs.hilt.android.compiler)

    // Security (for TokenManager)
    api(project(":core-security"))

    // Domain
    api(project(":domain"))
}
