plugins {
    id("com.android.application")
}

android {
    namespace = "com.judasui.module"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.judasui.module"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}

dependencies {
    compileOnly("io.github.libxposed:api:102.0.0")
}
