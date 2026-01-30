package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // ===== Locators =====
    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton   = By.cssSelector("button[type='submit']");
    private final By errorMessage  = By.cssSelector(".oxd-alert-content-text");

    // ===== Actions =====

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        return this;
    }

    public LoginPage enterUsername(String username) {
        actions.type(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        actions.type(passwordInput, password);
        return this;
    }

    public void submitLogin() {
        actions.click(loginButton);
    }

    // ===== Business methods =====

    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        submitLogin();
    }

//    public boolean isErrorDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage))
//                .isDisplayed();
//    }
}
