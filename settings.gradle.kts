rootProject.name = "controlify-steamworks"

// The root project is the FFM backend, which keeps its original coordinates
include("controlify-steamworks-api")
project(":controlify-steamworks-api").projectDir = file("api")
include("controlify-steamworks-jna")
project(":controlify-steamworks-jna").projectDir = file("jna")
include("tests")
