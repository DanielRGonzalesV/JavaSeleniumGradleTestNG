package org.example.pages;

import org.example.core.UiActions;
import org.example.utils.Config;
import org.example.webDriver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This method represents base page.
 */
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected final UiActions actions;


    /**
     * Constructor method.
     */
    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Config.getTimeout());
        this.actions = new UiActions(driver, wait);
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
