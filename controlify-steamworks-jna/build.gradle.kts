plugins {
    id("steamworks-java21")
    id("steamworks-publishing")
}

dependencies {
    api(project(":controlify-steamworks-api"))

    // Provided by Minecraft. This is the version that 1.21.1 ships.
    compileOnly("net.java.dev.jna:jna:5.14.0")

    testImplementation(project(":contract-tests"))
    testRuntimeOnly("net.java.dev.jna:jna:5.14.0")
}
