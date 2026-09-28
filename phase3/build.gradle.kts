plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktlint)
    application
}

application {
    mainClass.set("com.wsr.nn.sample.phase3.MainKt")
}

dependencies {
    implementation(projects.phase1)
    implementation(projects.phase2)

    testImplementation(libs.kotlin.test)
}
