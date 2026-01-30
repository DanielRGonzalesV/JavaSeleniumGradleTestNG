package org.example.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.example.utils.Config;
import org.example.webDriver.DriverManager;

public class Hooks {

    @Before
    public void beforeScenario() {
        DriverManager.initDriver(Config.getBrowser());
    }

    @After
    public void afterScenario() {
        DriverManager.quitDriver();
    }
}
