plugins {
    id("java-conventions")
}

description = "search"


dependencies {
    implementation(project(":02-share"))
    implementation("org.springframework.boot:spring-boot-starter-kafka")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-data-elasticsearch")

    runtimeOnly("com.h2database:h2")

    developmentOnly("org.springframework.boot:spring-boot-docker-compose")

    testImplementation ("org.testcontainers:testcontainers-junit-jupiter")
    testImplementation ("org.testcontainers:testcontainers-elasticsearch")
    testImplementation ("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.springframework.boot:spring-boot-starter-kafka-test")
    testImplementation ("org.springframework.boot:spring-boot-starter-data-elasticsearch-test")
}

tasks.named<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
    enabled = true
}