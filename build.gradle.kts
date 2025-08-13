//plugins {
//    kotlin("jvm") version "1.9.24"
//    application
//}
//
//group = "com.example"
//version = "1.0-SNAPSHOT"
//
//application {
//    mainClass.set("AppKt")
//}
//
//repositories {
//    mavenCentral()
//}
//
//dependencies {
//    // Dropwizard core + testing
//    implementation("io.dropwizard:dropwizard-core:1.3.29")
//    testImplementation("io.dropwizard:dropwizard-testing:1.3.29")
//
//    // Jackson Kotlin module
//    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.9.10")
//
//    // Kotlin stdlib
//    implementation(kotlin("stdlib"))
//
//    // JAX-RS API
//    implementation("javax.ws.rs:javax.ws.rs-api:2.1.1")
//
//    // Logging
////    implementation("org.slf4j:slf4j-api:1.7.36")
////    implementation("ch.qos.logback:logback-classic:1.2.13")
//
//    // JUnit 4
//    testImplementation("junit:junit:4.13.2")
//
//    // Mockito and Mockito-Kotlin
//    testImplementation("org.mockito:mockito-core:4.11.0")
//    testImplementation("org.mockito.kotlin:mockito-kotlin:5.2.1")
//
//    // Kotlin test + JUnit support
//    testImplementation("org.jetbrains.kotlin:kotlin-test")
//    testImplementation("org.jetbrains.kotlin:kotlin-test-junit")
//}
//
//kotlin {
//    jvmToolchain {
//        languageVersion.set(JavaLanguageVersion.of(21))
//    }
//}
//
//tasks.named<JavaExec>("run") {
//    args = listOf("server", "src/main/resources/config.yml")
//}
//
//tasks.test {
//    useJUnit()
//}

plugins {
    kotlin("jvm") version "1.9.24"
    application
}

group = "com.example"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("AppKt")  // Your main class
}

repositories {
    mavenCentral()
}

dependencies {
    // Dropwizard core + testing (make sure versions match)
    implementation("io.dropwizard:dropwizard-core:1.3.29")
    testImplementation("io.dropwizard:dropwizard-testing:1.3.29")

    // Jackson Kotlin module for JSON support
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.9.10")

    // Kotlin standard library
    implementation(kotlin("stdlib"))

    // JAX-RS API for REST annotations
    implementation("javax.ws.rs:javax.ws.rs-api:2.1.1")

    // Optional Logging, uncomment if needed
    // implementation("org.slf4j:slf4j-api:1.7.36")
    // implementation("ch.qos.logback:logback-classic:1.2.13")

    // JUnit 4 for testing
    testImplementation("junit:junit:4.13.2")

    // Mockito + Mockito-Kotlin for mocks
    testImplementation("org.mockito:mockito-core:4.11.0")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.2.1")

    // Kotlin test and JUnit integration
    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit")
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
    useJUnit()  // Using JUnit 4 platform (Dropwizard and your tests use JUnit4)
}
