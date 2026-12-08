plugins {
    java
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "hexlet.code"
version = "0.0.1-SNAPSHOT"
description = "demo"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-webflux")
    testImplementation("org.springframework.boot:spring-boot-starter-webflux-test")
    implementation("org.springframework.boot:spring-boot-starter")

    implementation("org.springframework.boot:spring-boot-h2console")
    implementation("org.springframework.boot:spring-boot-starter-data-r2dbc")
    implementation("io.r2dbc:r2dbc-h2")
    runtimeOnly("com.h2database:h2")
    testImplementation("org.postgresql:postgresql:42.7.15")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-starter-r2dbc-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")




    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    testCompileOnly("org.projectlombok:lombok")
    testAnnotationProcessor("org.projectlombok:lombok")

    // Эта зависимость необходима для интеграции TestContainer с JUnit
    testImplementation("org.testcontainers:junit-jupiter:1.21.4")
    // Основная зависимость библиотеки
    testImplementation("org.testcontainers:testcontainers:1.21.4")
    // Эта зависимость предоставляет поддержку для создания контейнеров PostgreSQL и настройки базы
    testImplementation("org.testcontainers:postgresql:1.21.4")
    // дополнение для связки с R2DBC
    testImplementation("org.postgresql:r2dbc-postgresql")

    testImplementation("net.javacrumbs.json-unit:json-unit-assertj:6.4.0")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
