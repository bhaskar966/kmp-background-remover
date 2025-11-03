import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    id("maven-publish")
}

group = "io.github.bhaskar966.kmp"
version = "1.0.0-alpha01"

kotlin {
    androidLibrary {
        namespace = "io.github.bhaskar966.kmp.backgroundremover"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = 24

        withHostTestBuilder {}.configure {}
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }

        compilations.configureEach {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget.set(JvmTarget.JVM_11)
                }
            }
        }
    }

    // iOS Targets
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    // Desktop Target
    jvm("desktop") {
        compilations.configureEach {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget.set(JvmTarget.JVM_11)
                }
            }
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
        }

        androidMain.dependencies {
            implementation(libs.mlkit.subject.segmentation)
            implementation(libs.kotlinx.coroutines.play.services)
            implementation(libs.segmentation.selfie)
        }

        val desktopMain by getting {
            dependencies {
                implementation(libs.onnxruntime)
            }
        }
    }
}

// GitHub Packages Publishing Configuration
publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/bhaskar966/kmp-background-remover")
            credentials {
                username = System.getenv("GITHUB_ACTOR") ?: findProperty("gpr.user") as String? ?: ""
                password = System.getenv("GITHUB_TOKEN") ?: findProperty("gpr.token") as String? ?: ""
            }
        }

        // Also publish to local maven for easy testing
        mavenLocal()
    }

    publications.withType<MavenPublication> {
        pom {
            name.set("KMP Background Remover")
            description.set("Cross-platform background removal library for Kotlin Multiplatform using ONNX Runtime. Supports Android, iOS, and Desktop.")
            url.set("https://github.com/bhaskar9666/kmp-background-remover")

            licenses {
                license {
                    name.set("Apache License 2.0")
                    url.set("https://opensource.org/licenses/Apache-2.0")
                }
            }

            developers {
                developer {
                    id.set("deybhaskar966")
                    name.set("Bhaskar Dey")
                    email.set("deybhaskar999@gmail.com")
                }
            }

            scm {
                connection.set("scm:git:git://github.com/bhaskar966/kmp-background-remover.git")
                developerConnection.set("scm:git:ssh://github.com/bhaskar966/kmp-background-remover.git")
                url.set("https://github.com/bhaskar966/kmp-background-remover")
            }
        }
    }
}
