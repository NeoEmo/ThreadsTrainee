plugins {
    id("java")
}

group = "hexlet.code"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

sourceSets {
    main {
        java {
            exclude("hexlet/code/a5/demo/**")
        }
    }
    test {
        java {
            exclude("hexlet/code/a5/demo/**")
        }
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("net.javacrumbs.json-unit:json-unit-assertj:6.4.0")

}

tasks.test {
    useJUnitPlatform()
}