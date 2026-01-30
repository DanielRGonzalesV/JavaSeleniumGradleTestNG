package org.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"org.example.steps", "org.example.hooks"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
)
public class CucumberRunnerTest extends AbstractTestNGCucumberTests {

    @Test
    public void runCucumber() {
        // No hace nada.
        // Su única función es que Gradle descubra al menos 1 test.
    }
}