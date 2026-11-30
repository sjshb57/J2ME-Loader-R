plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ru.playsoftware.j2meloader.dexlib"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        minSdk = 23
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    lint {
        abortOnError = false
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

dependencies {
    implementation(fileTree("libs") { include("*.jar") })
    implementation(libs.zip4j)
    implementation(libs.asm)
    testImplementation(libs.junit)
}
