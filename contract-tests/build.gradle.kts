// The tests every backend has to pass. Each backend extends them in its own test source set. Not published.

plugins {
    id("steamworks-java21")
}

dependencies {
    api(project(":controlify-steamworks-api"))
    api(platform("org.junit:junit-bom:5.13.4"))
    api("org.junit.jupiter:junit-jupiter")
    runtimeOnly("org.junit.platform:junit-platform-launcher")
}
