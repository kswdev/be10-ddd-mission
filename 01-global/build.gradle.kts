plugins {
    id("java-conventions")
}

description = "global"

dependencies {
    implementation(project(":00-standard"))
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
}