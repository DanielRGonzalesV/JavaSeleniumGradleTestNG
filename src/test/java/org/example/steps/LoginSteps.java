package org.example.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pages.LoginPage;
import org.example.utils.Config;

import static org.testng.Assert.assertEquals;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage = new LoginPage();
        loginPage.open(Config.getBaseUrl());
    }

    @When("the user enters username {string} and password {string}")
    public void theUserEntersUsernameAndPassword(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @Then("the login is successful")
    public void theLoginIsSuccessful() {
     assertEquals(loginPage.getTitle(), "OrangeHRM");
    }
}