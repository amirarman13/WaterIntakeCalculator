plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "my.edu.utem.ftmk.waterintakecalculator"
    compileSdk = 37

    defaultConfig {
        applicationId = "my.edu.utem.ftmk.waterintakecalculator"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
}
