pluginManagement {
    includeBuild("build-logic")
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "controlify-steamworks"

include("controlify-steamworks-api")
include("controlify-steamworks-ffm")
include("controlify-steamworks-jna")
include("contract-tests")
