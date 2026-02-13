package org.example.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pages.DashboardPage;
import org.example.pages.ResultPage;
import org.testng.Assert;

public class DashboardSteps {

    DashboardPage dashboardPage;
    ResultPage resultPage;

    @Given("I go to wikipedia")
    public void iGoToWikipedia() {
        dashboardPage = new DashboardPage();
        dashboardPage.open("https://es.wikipedia.org/");
    }

    @When("I search {string}")
    public void iSearch(String dataToSearch) {
        dashboardPage.searchData(dataToSearch);
    }

    @Then("the {string} paragraph is displayed")
    public void theParagraphIsDisplayed(String arg0) {
        resultPage = new ResultPage();
        Assert.assertTrue(resultPage.isDisplayed());
    }

    @And("{string} player goals is {string}")
    public void playerGoalsIs(String arg0, String arg1) {

    }
}
