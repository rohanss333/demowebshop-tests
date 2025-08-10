package com.kibo.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.kibo.automation.framework.ConfigManager;
import com.kibo.automation.pages.LandingPage;
import com.kibo.automation.pages.LoginPage;

import io.qameta.allure.Description;

public class LoginTest extends BaseTest {

    @Test(groups = {"login"})
    @Description("Login with valid credentials and verify My account link is visible")
    public void loginWithValidCredentials() {
        LandingPage landingPage = new LandingPage(driver);
        landingPage.clickLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigManager.get("username"), ConfigManager.get("password"));

        boolean myAccountVisible = driver.getPageSource().contains("My account");
        Assert.assertTrue(myAccountVisible, "Expected 'My account' to be visible after login");
    }
}


