plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktlint)
}

dependencies {
    implementation(projects.phase1)
    implementation(projects.phase2)

    testImplementation(libs.kotlin.test)
}
