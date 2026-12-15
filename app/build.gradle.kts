import com.android.build.api.variant.ResValue
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.room)
}

android {
    namespace = "ru.playsoftware.j2meloader"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }
    ndkVersion = "30.0.16248370"

    defaultConfig {
        applicationId = "ru.playsoftware.j2meloader"
        minSdk = 23
        targetSdk = 37
        versionCode = 103
        versionName = "1.9.1"

        resValue("string", "app_name", rootProject.name)
        vectorDrawables.useSupportLibrary = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        ndk {
            abiFilters += listOf("arm64-v8a", "armeabi-v7a")
        }
    }

    androidResources {
        localeFilters += listOf("zh-rCN", "zh-rTW")
    }

    signingConfigs {
        create("release") {
            val keystorePropsFile = rootProject.file("keystore.properties")
            if (keystorePropsFile.exists()) {
                val keystoreProps = Properties()
                keystorePropsFile.inputStream().use { keystoreProps.load(it) }

                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
                storeFile = keystoreProps.getProperty("storeFile")?.let { file(it) }
                storePassword = keystoreProps.getProperty("storePassword")
            }
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }

        getByName("debug") {
            applicationIdSuffix = ".debug"
            isJniDebuggable = true
        }
    }

    lint {
        disable += setOf("MissingTranslation", "ExtraTranslation")
    }

    externalNativeBuild {
        ndkBuild {
            path = file("src/main/cpp/Android.mk")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        viewBinding = true
        prefab = true
        buildConfig = true
        resValues = true
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

androidComponents {
    onVariants(selector().all()) { variant ->
        if (variant.buildType == "debug") {
            variant.resValues.put(
                variant.makeResValueKey("string", "app_name"),
                ResValue("JL-Debug", null)
            )
        }

        val baseName = "${rootProject.name}-"

        variant.outputs.forEach { output ->
            output.outputFileName.set(
                output.versionName.map { versionName ->
                    "$baseName$versionName-${variant.buildType}.apk"
                        .replace(Regex("-+"), "-")
                        .replace(Regex(" +"), "_")
                }
            )
        }
    }
}

room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    implementation(project(":dexlib"))

    // AndroidX
    implementation(libs.room.runtime)
    implementation(libs.room.rxjava2)
    annotationProcessor(libs.room.compiler)
    implementation(libs.constraintlayout)
    implementation(libs.activity)
    implementation(libs.appcompat)
    implementation(libs.recyclerview)
    implementation(libs.material)
    implementation(libs.preference)

    // Networking and APIs
    implementation(libs.volley)
    implementation(libs.gson)
    implementation(libs.guava)

    // Threads, streams and archives
    implementation(libs.rxandroid)
    implementation(libs.zip4j)

    // Audio, video and graphics
    implementation(libs.pngj)
    implementation(libs.oboe)
    implementation(libs.camera.core)
    implementation(libs.camera.camera2)
    implementation(libs.camera.lifecycle)
    implementation(libs.camera.view)
    implementation(libs.smart.exception)
    implementation(files("libs/ffmpeg-kit-lts-ndk-r25-16k.aar"))

    // Android UI
    implementation(libs.filepicker)
    implementation(libs.ambilwarna)

    // Testing and crash reports
    androidTestImplementation(libs.android.test.runner)
    androidTestImplementation(libs.android.test.junit)
    testImplementation(libs.junit)
    implementation(libs.acra.dialog)

    // Annotation processors
    annotationProcessor(libs.kotlin.metadata.jvm)
    compileOnly(libs.auto.service.annotations)
    annotationProcessor(libs.auto.service)
}
