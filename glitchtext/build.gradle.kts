import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.vanniktech.mavenPublish)
}

group = "io.github.eduardomcb"
version = "1.0.0"

kotlin {
    androidTarget {
        publishLibraryVariants("release")
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "GlitchTextLib"
            isStatic = true
        }
    }

    jvm()

    js {
        browser()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.compose.runtime)
            api(libs.compose.foundation)
            api(libs.compose.material3)
            api(libs.compose.ui)
        }
    }
}

android {
    namespace = "io.github.eduardomcb.glitchtext"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

mavenPublishing {
    publishToMavenCentral(com.vanniktech.maven.publish.SonatypeHost.CENTRAL_PORTAL)
    coordinates(group.toString(), "glitchtext", version.toString())

    pom {
        name.set("GlitchText Compose")
        description.set("A pure Compose Multiplatform library for text rendering with a digital glitch effect and chromatic aberration.")
        inceptionYear.set("2026")
        url.set("https://github.com/eduardomcb/glitchtext-compose")

        licenses {
            license {
                name.set("The MIT License")
                url.set("https://opensource.org/licenses/MIT")
            }
        }

        developers {
            developer {
                id.set("eduardomcb")
                name.set("Eduardo Mateus Costa Barros")
                url.set("https://github.com/eduardomcb")
            }
        }

        scm {
            url.set("https://github.com/eduardomcb/glitchtext-compose")
            connection.set("scm:git:git://github.com/eduardomcb/glitchtext-compose.git")
            developerConnection.set("scm:git:ssh://git@github.com/eduardomcb/glitchtext-compose.git")
        }
    }

    signAllPublications()
}