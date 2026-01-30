package org.example.webDriver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * This class is going to handle WebDriver that is being used.
 */
public final class DriverManager {

    private static final Logger LOG = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {}

    public static void initDriver(Browser browser) {
        if (DRIVER.get() == null) {
            WebDriver driver = DriverFactory.getDriver(browser).initWebDriver();
            driver.manage().window().maximize();
            DRIVER.set(driver);

            LOG.info("Driver initialized for thread: {}", Thread.currentThread().threadId());
        }
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
            LOG.info("Driver closed for thread: {}", Thread.currentThread().threadId());
        }
    }
}

