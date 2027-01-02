plugins {
    id("java-conventions")
}

description = "share"

dependencies {
    implementation(project(":00-standard"))
    implementation(project(":01-global"))
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
}
