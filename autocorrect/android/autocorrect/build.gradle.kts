import java.util.zip.ZipOutputStream

plugins {
    id("com.android.library")
    id("io.github.exterastuff.plugin")
}

android {
    namespace = "app.autocorrect.engine"
    compileSdk = 36

    defaultConfig {
        minSdk = 29
        ndk { abiFilters += "arm64-v8a" }
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    implementation("com.microsoft.onnxruntime:onnxruntime-android:1.32.0")
    implementation(project(":llama-kt"))
    // ONNX Runtime references these annotation types from its Android telemetry classes.
    implementation("androidx.annotation:annotation:1.9.1")
    testImplementation("junit:junit:4.13.2")
}

val emptyTelegramJar = layout.buildDirectory.file("empty-host/Telegram.jar")
val prepareEmptyTelegramJar = tasks.register("prepareEmptyTelegramJar") {
    outputs.file(emptyTelegramJar)
    doLast {
        val target = emptyTelegramJar.get().asFile
        target.parentFile.mkdirs()
        ZipOutputStream(target.outputStream()).use { }
    }
}

extera {
    telegram {
        jar.set(emptyTelegramJar)
    }
    shadow {
        targetPackage.set("app.autocorrect.engine.shaded")
        relocate("kotlin")
    }
    r8 {
        minSdk.set(26)
        proguardFiles.from(file("proguard-rules.pro"))
    }
    dexOutputDir.set(layout.buildDirectory.dir("outputs/dex"))
}

tasks.named("processTelegramJar").configure {
    dependsOn(prepareEmptyTelegramJar)
}
