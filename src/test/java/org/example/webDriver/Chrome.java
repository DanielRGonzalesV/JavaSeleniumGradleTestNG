package org.example.webDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.example.utils.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Thi class represents the GoogleChrome WebDriver.
 */
public class Chrome implements IDriver {

    private static final Logger LOG = LogManager.getLogger(Chrome.class.getSimpleName());

    /**
     * This method is going to retrieve the instance of the Google Chrome WebDriver.
     *
     * @return Chrome driver
     */
    @Override
    public WebDriver initWebDriver() {
        LOG.info("Initializing Google Chrome Driver...");
        WebDriverManager.chromedriver().create();
        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--disable-notifications",
                "--disable-extensions",
                "--disable-popup-blocking",
                "--start-maximized",
                "--lang=en"
        );
        if (Config.isHeadless()) options.addArguments("--headless=new");

        return new ChromeDriver(options);
    }
}
