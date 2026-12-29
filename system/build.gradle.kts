plugins {
    id("kotlin-spring-conventions")
    `java-library`
}

dependencies {
    // 서비스가 Pageable · Slice를 반환 타입으로 노출하므로 api로 선언한다.
    api("org.springframework.boot:spring-boot-starter-data-jpa")
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
    testRuntimeOnly("com.h2database:h2")
}
