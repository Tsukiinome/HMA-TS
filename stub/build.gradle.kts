plugins {
    alias(libs.plugins.agp.lib)
}

android {
    namespace = "io.github.tsukiinome.stub"
}

dependencies {
    implementation(libs.androidx.annotation.jvm)
}
