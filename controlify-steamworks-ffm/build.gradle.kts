plugins {
    id("steamworks-java")
    id("steamworks-publishing")
}

dependencies {
    api(project(":controlify-steamworks-api"))
    compileOnly("org.jetbrains:annotations:26.1.0")

    testImplementation(project(":contract-tests"))
}

tasks.test {
    jvmArgs("--enable-native-access=ALL-UNNAMED")
}
