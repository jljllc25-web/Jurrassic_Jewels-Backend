plugins {
    kotlin("jvm") version "1.9.25"
    kotlin("plugin.spring") version "1.9.25"
    id("org.springframework.boot") version "3.5.5"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "org.example"
version = "0.0.1-SNAPSHOT"
description = "server"

// Profile configuration - change this line to switch between dev and prod
val profile = project.findProperty("profile")?.toString() ?: "prod"

// Debug: Print the actual profile being used
println("🔍 DEBUG: Profile detected as: '$profile'")
println("🔍 DEBUG: project.findProperty('profile') = ${project.findProperty("profile")}")
println("🔍 DEBUG: Default fallback = 'prod'")

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.flywaydb:flyway-core")
    implementation("org.flywaydb:flyway-mysql")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-webflux")
    implementation("mysql:mysql-connector-java:8.0.33")
    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
    implementation("io.jsonwebtoken:jjwt-impl:0.11.5")
    implementation("io.jsonwebtoken:jjwt-jackson:0.11.5")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.2")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor:1.7.3")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.security:spring-security-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation("com.intuit.quickbooks-online:ipp-v3-java-devkit:6.0.7") {
        exclude(group = "org.slf4j")
    }
    implementation("com.intuit.quickbooks-online:ipp-v3-java-data:6.0.7")
    implementation("com.intuit.quickbooks-online:oauth2-platform-api:6.0.7") {
        exclude(group = "org.slf4j")
    }
    implementation("com.intuit.quickbooks-online:payments-api:5.0.0") {
        exclude(group = "org.slf4j")
    }
}

// Configure Spring Boot with profile
springBoot {
    buildInfo()
}

// Configure application properties based on profile
tasks.withType<org.springframework.boot.gradle.tasks.run.BootRun> {
    jvmArgs = listOf(
        "-Dspring.profiles.active=$profile",
        "-Dserver.port=${if (profile == "prod") "8080" else "8080"}"
    )
    doFirst {
        println("🚀 Starting Spring Boot Application")
        println("📊 Gradle Profile: $profile")
        println("🌐 Spring Profile Active: $profile")
    }
}

tasks.withType<org.springframework.boot.gradle.tasks.bundling.BootJar> {
    // BootJar doesn't need system properties, it's a build task
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

// Convenient tasks for different profiles
tasks.register("dev") {
    group = "application"
    description = "Run server in development mode with QuickBooks SANDBOX"
    dependsOn("bootRun")
    doFirst {
        println("🚀 Starting Jurassic Jewels Server in DEVELOPMENT mode")
        println("📊 Profile: $profile")
        println("🏖️  QuickBooks Environment: SANDBOX (test payments only)")
        println("🌐 Server will be available at: http://localhost:8080")
        println("🔧 Development features enabled: SQL logging, devtools, etc.")
    }
}

tasks.register("prod") {
    group = "application"
    description = "Run server in production mode with QuickBooks PRODUCTION"
    dependsOn("bootRun")
    doFirst {
        println("🚀 Starting Jurassic Jewels Server in PRODUCTION mode")
        println("📊 Profile: $profile")
        println("💰 QuickBooks Environment: PRODUCTION (real payments)")
        println("🌐 Server will be available at: http://localhost:8080")
        println("🔒 Production features enabled: SSL, validation, minimal logging")
    }
}

tasks.register("buildProd") {
    group = "build"
    description = "Build production JAR with production profile"
    dependsOn("bootJar")
    doFirst {
        println("🏗️  Building production JAR with profile: $profile")
    }
}

// Profile-specific configurations
when (profile) {
    "dev" -> {
        println("🔧 Development profile activated")
        println("🏖️  QuickBooks environment set to: SANDBOX")
        // Development-specific configurations can go here
        // QuickBooks will use sandbox environment
    }
    "prod" -> {
        println("🚀 Production profile activated")
        println("💰 QuickBooks environment set to: PRODUCTION")
        // Production-specific configurations can go here
        // QuickBooks will use production environment
    }
    else -> {
        println("⚠️  Unknown profile '$profile', using development defaults")
        println("🏖️  QuickBooks environment set to: SANDBOX (default)")
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
