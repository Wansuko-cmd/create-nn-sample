plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktlint)
}

dependencies {
    implementation(projects.phase1)

    testImplementation(libs.kotlin.test)
}
