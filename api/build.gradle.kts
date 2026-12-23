plugins {
    `java-library`
    `maven-publish`
}


// Limits both the bytecode and the visible JDK API, and lets Java 21 projects resolve the published module
tasks.withType<JavaCompile>().configureEach {
    options.release = 21
}

publishing {
    publications {
        register<MavenPublication>("api") {
            from(components["java"])
        }
    }
}
