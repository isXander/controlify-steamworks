import org.gradle.api.attributes.java.TargetJvmVersion

// Tests both backends, each on the oldest Java version it supports. Not published.

plugins {
    `java-library`
}

dependencies {
    testImplementation(project(":controlify-steamworks-api"))
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.compileTestJava {
    options.release = 21
}

fun registerBackendTest(backend: String, javaVersion: Int, vararg dependencies: Any): TaskProvider<Test> {
    val backendClasspath = configurations.create("${backend}Backend") {
        isCanBeConsumed = false
        extendsFrom(configurations.testRuntimeClasspath.get())
        attributes {
            attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_RUNTIME))
            attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, javaVersion)
        }
    }
    dependencies.forEach { project.dependencies.add(backendClasspath.name, it) }

    return tasks.register<Test>("${backend}Test") {
        description = "Tests the $backend backend on Java $javaVersion."
        group = LifecycleBasePlugin.VERIFICATION_GROUP
        testClassesDirs = sourceSets.test.get().output.classesDirs
        classpath = sourceSets.test.get().output + backendClasspath
        javaLauncher = javaToolchains.launcherFor { languageVersion = JavaLanguageVersion.of(javaVersion) }
        useJUnitPlatform()
        if (backend == "ffm") jvmArgs("--enable-native-access=ALL-UNNAMED")
        systemProperty("steam.test.backend", backend)
        testLogging {
            events("passed", "skipped", "failed")
            showStandardStreams = true
            exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        }
    }
}

val jnaTest = registerBackendTest("jna", 21, project(":controlify-steamworks-jna"), "net.java.dev.jna:jna:5.14.0")
val ffmTest = registerBackendTest("ffm", 25, project(":"))

tasks.test {
    enabled = false
}

tasks.check {
    dependsOn(jnaTest, ffmTest)
}
