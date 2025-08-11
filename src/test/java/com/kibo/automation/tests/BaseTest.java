package com.kibo.automation.tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.kibo.automation.framework.ConfigManager;
import com.kibo.automation.framework.DriverManager;

import io.qameta.allure.Attachment;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver(Boolean.parseBoolean(System.getProperty("headless", "false")));
        driver = DriverManager.getDriver();
        driver.get(ConfigManager.get("baseUrl"));
    }

e    
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (!result.isSuccess()) {
            saveScreenshotOnFailure();
        }
        // Always attach final page screenshot per test
        com.kibo.automation.framework.AllureUtils.attachScreenshot(driver, "Final state");
        DriverManager.quitDriver();
    }

    @Attachment(value = "Failure Screenshot", type = "image/png")
    public byte[] saveScreenshotOnFailure() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}


