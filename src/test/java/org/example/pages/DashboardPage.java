package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage{

    private final By searchBox = By.name("search");
    private final By searchButton = By.className("cdx-button.cdx-search-input__end-button");

    public DashboardPage open(String baseUrl) {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        return this;
    }

    public DashboardPage searchData(String data){
        actions.type(searchButton, data);
        actions.click(searchButton);
        return this;
    }


}
