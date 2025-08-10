package com.kibo.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage extends BasePage {
    private final By loginLink = By.cssSelector("a[href='/login']");
    private final By searchInput = By.cssSelector("input#small-searchterms");
    private final By searchButton = By.cssSelector("input.button-1.search-box-button");

    public LandingPage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        click(loginLink);
    }

    public void search(String query) {
        type(searchInput, query);
        click(searchButton);
    }
}


