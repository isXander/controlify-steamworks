plugins {
    `java-library`
}

group = "dev.isxander.steam"
version = "1.65-${providers.environmentVariable("GITHUB_RUN_NUMBER").getOrElse("local")}"

repositories {
    mavenCentral()
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

tasks.test {
    useJUnitPlatform()
}
