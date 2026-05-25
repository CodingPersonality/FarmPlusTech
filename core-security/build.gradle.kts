plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.detekt)
}

android {
    namespace = "com.patel.farmplustech.core.security"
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
    // DataStore & Security
    api(libs.datastore.preferences)
    api(libs.androidx.security.crypto)
    api(libs.sqlcipher)
    api(libs.androidx.sqlite.ktx)
    api(libs.androidx.biometric)

    // Hilt
    api(libs.hilt.android)
    ksp(libs.hilt.android.compiler)

    // Play Integrity & Coroutines
    api(libs.play.integrity)
    api(libs.kotlinx.coroutines.play.services)
    api(libs.timber)

    // Domain
    api(project(":domain"))
}
