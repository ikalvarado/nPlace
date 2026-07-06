// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.compose.compiler) apply false
}

tasks.register<Exec>("installGitHooks") {
    group = "git"
    description = "Configures local git repository to use shared hooks."
    commandLine("git", "config", "core.hooksPath", ".githooks")
    isIgnoreExitValue = true
}

// Automatically configure Git hooks during the Gradle configuration phase or clean task execution
tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
    dependsOn("installGitHooks")
}
