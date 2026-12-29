plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
}

// 기존 루트 build.gradle.kts의 plugins 버전을 그대로 옮긴 것이다.
dependencies {
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21")
    implementation("org.jetbrains.kotlin:kotlin-allopen:2.4.21")
    implementation("org.jetbrains.kotlin:kotlin-noarg:2.4.21")
    implementation("org.springframework.boot:spring-boot-gradle-plugin:4.2.0")
    implementation("io.spring.gradle:dependency-management-plugin:1.1.7")
}
