package com.kibo.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {
    // For "Simple Computer" product (id 75) selectors are stable on Demo Web Shop
    private final By processorRadioButton = By.xpath("//*[contains(text(),'Slow')]/preceding-sibling::input");
    private final By addToCartButton = By.cssSelector("input[id^='add-to-cart-button-'], input.button-1.add-to-cart-button");
    private final By barNotification = By.cssSelector("div.bar-notification.success");
    private final By shoppingCartLinkInBar = By.cssSelector("div.bar-notification.success a[href='/cart']");
    private final By productTitle = By.cssSelector("div.product-name h1");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void waitForProductPage() {
        com.kibo.automation.framework.AllureUtils.step("Wait for product page", driver, () -> {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        });
    }

    public void chooseProcessorByVisibleText(String visibleText) {
        if (isPresent(processorRadioButton)) {
            com.kibo.automation.framework.AllureUtils.step("Select processor option: " + visibleText, driver, () -> {
                wait.until(ExpectedConditions.elementToBeClickable(processorRadioButton));
                click(processorRadioButton);
            });
        }
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public void openCartFromNotification() {
        com.kibo.automation.framework.AllureUtils.step("Open cart from notification", driver, () -> {
            wait.until(ExpectedConditions.visibilityOfElementLocated(barNotification));
            if (isPresent(shoppingCartLinkInBar)) {
                click(shoppingCartLinkInBar);
            }
        });
    }
}


