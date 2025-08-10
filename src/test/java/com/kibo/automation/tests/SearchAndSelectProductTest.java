package com.kibo.automation.tests;

import org.testng.annotations.Test;

import com.kibo.automation.pages.HomePage;
import com.kibo.automation.pages.LandingPage;

import io.qameta.allure.Description;

public class SearchAndSelectProductTest extends BaseTest {

    @Test(groups = {"search"})
    @Description("Search 'Simple Computer' and open the product details page")
    public void searchAndOpenProduct() {
        LandingPage landingPage = new LandingPage(driver);
        landingPage.search("Simple Computer");

        HomePage homePage = new HomePage(driver);
        homePage.openSimpleComputerFromResults();
    }
}


