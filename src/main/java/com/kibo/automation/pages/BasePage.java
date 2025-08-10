package com.kibo.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        try {
            com.kibo.automation.framework.AllureUtils.step("Click " + locator.toString(), driver, () -> {
                waitClickable(locator).click();
            });
        } catch (StaleElementReferenceException e) {
            com.kibo.automation.framework.AllureUtils.step("Retry Click " + locator.toString(), driver, () -> {
                waitClickable(locator).click();
            });
        }
    }

    protected void type(By locator, String value) {
        com.kibo.automation.framework.AllureUtils.step("Type '" + value + "' into " + locator.toString(), driver, () -> {
            WebElement element = waitVisible(locator);
            element.clear();
            element.sendKeys(value);
        });
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }
}


