package com.kibo.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By searchInput = By.cssSelector("input#small-searchterms");
    private final By searchButton = By.cssSelector("input.button-1.search-box-button");
    private final By simpleComputerResultLink = By.xpath("//h2[@class='product-title']/a[contains(.,'Simple Computer')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void searchProduct(String query) {
        type(searchInput, query);
        click(searchButton);
    }

    public void openSimpleComputerFromResults() {
        click(simpleComputerResultLink);
    }
}


