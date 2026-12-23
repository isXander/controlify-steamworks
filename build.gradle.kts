plugins {
    `java-library`
    `maven-publish`
}

val buildNumber = System.getenv("GITHUB_RUN_NUMBER") ?: "local"

allprojects {
    apply(plugin = "java-library")

    group = "dev.isxander.steam"
    version = "1.65-$buildNumber"

    repositories {
        mavenCentral()
    }

    java {
        toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    }
}

configure(listOf(rootProject, project(":controlify-steamworks-api"), project(":controlify-steamworks-jna"))) {
    apply(plugin = "maven-publish")

    java {
        withSourcesJar()
        withJavadocJar()
    }

    publishing {
        repositories {
            maven("https://maven.isxander.dev/releases") {
                name = "XanderMaven"
                credentials(PasswordCredentials::class)
            }
            // For trying unreleased builds in other projects: publish...ToLocalRepository
            maven(rootProject.layout.buildDirectory.dir("repo")) {
                name = "Local"
            }
        }
    }
}

dependencies {
    api(project(":controlify-steamworks-api"))
    compileOnly("org.jetbrains:annotations:26.1.0")
}

publishing {
    publications {
        register<MavenPublication>("ffm") {
            from(components["java"])
        }
    }
}
