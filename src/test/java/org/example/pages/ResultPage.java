package org.example.pages;

import org.openqa.selenium.By;

public class ResultPage extends BasePage{

    private final By mostGoalsLabel = By.id("Máximos_goleadores");

    public boolean isDisplayed(){
        return  actions.isVisible(mostGoalsLabel);
    }
}
