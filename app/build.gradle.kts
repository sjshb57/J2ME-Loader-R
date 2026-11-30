import com.android.build.api.variant.ResValue
import java.util.Properties
import java.util.jar.Manifest

plugins {
    alias(libs.plugins.android.application)
}

var midletArchivesBaseName: String? = null

val gitVersionCode = providers.exec {
    commandLine("git", "rev-list", "HEAD", "--count")
}.standardOutput.asText.get().trim().toInt()

fun getMidletManifestProperties(): java.util.jar.Attributes {
    val manifestFile = layout.projectDirectory.file(
        "src/midlet/resources/MIDLET-META-INF/MANIFEST.MF"
    ).asFile
    val manifest = Manifest()

    if (manifestFile.exists()) {
        manifestFile.inputStream().use { manifest.read(it) }
    }

    return manifest.mainAttributes
}

android {
    namespace = "ru.playsoftware.j2meloader"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }
    ndkVersion = libs.versions.ndk.get()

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
                storeFile = project.file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
            }
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("release")
        }

        getByName("debug") {
            applicationIdSuffix = ".debug"
            isJniDebuggable = true
            multiDexEnabled = true
            multiDexKeepProguard = file("multidex-config.pro")
        }
    }

    lint {
        disable += setOf("MissingTranslation", "ExtraTranslation")
    }

    flavorDimensions += "default"

    productFlavors {
        create("play") {
            dimension = "default"
            buildConfigField("boolean", "FULL_EMULATOR", "true")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
                "proguard-common.pro"
            )
            versionNameSuffix = "-play"
        }

        create("open") {
            dimension = "default"
            buildConfigField("boolean", "FULL_EMULATOR", "true")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
                "proguard-common.pro"
            )
            versionNameSuffix = "-open"
        }

        create("fdroid") {
            dimension = "default"
            buildConfigField("boolean", "FULL_EMULATOR", "true")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
                "proguard-common.pro"
            )
        }

        create("dev") {
            dimension = "default"
            buildConfigField("boolean", "FULL_EMULATOR", "true")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
                "proguard-common.pro"
            )
            versionNameSuffix = "-dev-$gitVersionCode"
        }

        // Variant dimension for creating an Android port from J2ME app source.
        create("midlet") {
            dimension = "default"
            buildConfigField("boolean", "FULL_EMULATOR", "false")

            val props = getMidletManifestProperties()
            val midletName = props.getValue("MIDlet-Name").trim()
            val apkName = midletName
                .replace(Regex("""[/\\:*?"<>|]"""), "")
                .replace(' ', '_')

            applicationId = "com.example.androidlet.${apkName.lowercase()}"
            versionName = props.getValue("MIDlet-Version")
            resValue("string", "app_name", midletName)
            midletArchivesBaseName = apkName

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-midlet.pro",
                "proguard-common.pro"
            )
        }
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
}

androidComponents {
    onVariants(selector().all()) { variant ->
        if (variant.buildType == "debug" && variant.flavorName != "midlet") {
            variant.resValues.put(
                variant.makeResValueKey("string", "app_name"),
                ResValue("JL-Debug", null)
            )
        }

        val baseName = if (variant.flavorName == "midlet") {
            "${midletArchivesBaseName ?: rootProject.name}-"
        } else {
            "${rootProject.name}-"
        }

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
    implementation(libs.ffmpeg.kit)
    implementation(libs.oboe)
    implementation(libs.camera.core)
    implementation(libs.camera.camera2)
    implementation(libs.camera.lifecycle)
    implementation(libs.camera.view)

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
