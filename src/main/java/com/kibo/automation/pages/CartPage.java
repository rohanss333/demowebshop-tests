package com.kibo.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private final By cartTable = By.cssSelector("table.cart");
    private final By termsCheckbox = By.cssSelector("input#termsofservice");
    private final By checkoutButton = By.cssSelector("button#checkout, input#checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isPresent(cartTable);
    }

    public void acceptTerms() {
        com.kibo.automation.framework.AllureUtils.step("Accept terms of service", driver, () -> {
            if (isPresent(termsCheckbox) && !driver.findElement(termsCheckbox).isSelected()) {
                click(termsCheckbox);
            }
        });
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }
}


