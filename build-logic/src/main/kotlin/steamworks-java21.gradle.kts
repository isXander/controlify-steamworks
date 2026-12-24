plugins {
    id("steamworks-java")
}

// The toolchain stays on the newest JDK. This limits both the bytecode and the visible JDK API,
// and lets Java 21 projects resolve the published module.
tasks.withType<JavaCompile>().configureEach {
    options.release = 21
}

tasks.test {
    javaLauncher = javaToolchains.launcherFor {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
