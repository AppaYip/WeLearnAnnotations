plugins {
    id("java")
}

dependencies {
    implementation(project(":annotations"))
    annotationProcessor(project(":processor"))
}
