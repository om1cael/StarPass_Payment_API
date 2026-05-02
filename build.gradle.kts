plugins {
    java
    id("org.springframework.boot") version "4.0.6"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.om1cael"
version = "0.0.1-SNAPSHOT"
description = "StarPass_Payment_API"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(26)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-amqp")
    implementation("tools.jackson.core:jackson-core:3.1.2")
    implementation("tools.jackson.core:jackson-databind:3.1.2")
    testImplementation("org.springframework.boot:spring-boot-starter-amqp-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
