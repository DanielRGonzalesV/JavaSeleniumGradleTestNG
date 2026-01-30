import org.gradle.api.tasks.testing.Test

plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.seleniumhq.selenium:selenium-java:4.40.0")
    testImplementation("io.github.bonigarcia:webdrivermanager:6.3.3")

    testImplementation("io.cucumber:cucumber-java:7.34.2")
    testImplementation("io.cucumber:cucumber-testng:7.34.2")

    testImplementation("org.testng:testng:7.12.0")

    implementation("org.apache.logging.log4j:log4j-slf4j2-impl:2.25.3")
}


tasks.test {
    useTestNG()
    systemProperties(System.getProperties().map {
        it.key.toString() to it.value
    }.toMap())
}


val forwardedProps = listOf(
    "browser",
    "baseUrl",
    "timeoutSeconds",
    "headless"
)
tasks.register<Test>("runTest") {
    group = "verification"
    description = "Runs Cucumber/TestNG tests using gradle.properties configuration"

    dependsOn("testClasses")

//    useTestNG()
        useTestNG {
        suites(file("src/test/resources/testng.xml"))
    }
    setScanForTestClasses(false)
    include("**/CucumberRunnerTest.class")
//    useTestNG {
//        suites(file("src/test/resources/testng.xml"))
//    }
//    setScanForTestClasses(false)

    testClassesDirs = sourceSets.test.get().output.classesDirs
    classpath = sourceSets.test.get().runtimeClasspath

    doFirst {
        println("testClassesDirs = ${testClassesDirs.files}")
        println("classpath size = ${classpath.files.size}")
        println("suite = ${file("src/test/resources/testng.xml").absolutePath}")
    }
}