plugins {
    kotlin("jvm") version "1.9.24"
    application
}

group = "com.example"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("AppKt")
}

repositories {
    mavenCentral()
}

dependencies {
    // Dropwizard core (same version for testing)
    implementation("io.dropwizard:dropwizard-core:1.3.29")
    testImplementation("io.dropwizard:dropwizard-testing:1.3.29")

    // JSON with Kotlin support
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.9.10")

    // Kotlin stdlib
    implementation(kotlin("stdlib"))

    // JAX-RS
    implementation("javax.ws.rs:javax.ws.rs-api:2.1.1")
    testImplementation("org.mockito:mockito-core:5.11.0")
    // Mockito core
    testImplementation("org.mockito:mockito-core:5.11.0")
    // For Kotlin support (recommended)
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.2.1")
    // Logging
    implementation("org.slf4j:slf4j-api:1.7.36")
    implementation("ch.qos.logback:logback-classic:1.2.13")

    // JUnit 5
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.2")
    testImplementation("org.junit.jupiter:junit-jupiter-engine:5.10.2")
}

kotlin {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.named<JavaExec>("run") {
    args = listOf("server", "src/main/resources/config.yml")
}

tasks.test {
    useJUnitPlatform()
}