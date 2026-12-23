plugins {
    `java-library`
    `maven-publish`
}


dependencies {
    api(project(":controlify-steamworks-api"))

    // Provided by Minecraft. This is the version that 1.21.1 ships.
    compileOnly("net.java.dev.jna:jna:5.14.0")
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 21
}

publishing {
    publications {
        register<MavenPublication>("jna") {
            from(components["java"])
        }
    }
}
