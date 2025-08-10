package com.kibo.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.kibo.automation.framework.ConfigManager;
import com.kibo.automation.pages.CartPage;
import com.kibo.automation.pages.CheckoutPage;
import com.kibo.automation.pages.HomePage;
import com.kibo.automation.pages.LandingPage;
import com.kibo.automation.pages.LoginPage;
import com.kibo.automation.pages.ProductPage;

import io.qameta.allure.Description;

public class AddToCartAndBuyNowTest extends BaseTest {

    @Test(groups = {"cart", "checkout"})
    @Description("Add Simple Computer to cart, open cart, accept terms, and proceed to checkout")
    public void addToCartAndCheckout() {
        LandingPage landingPage = new LandingPage(driver);
        landingPage.clickLogin();
        new LoginPage(driver).login(ConfigManager.get("username"), ConfigManager.get("password"));
        landingPage.search("Simple Computer");

        HomePage homePage = new HomePage(driver);
        homePage.openSimpleComputerFromResults();

        ProductPage productPage = new ProductPage(driver);
        productPage.waitForProductPage();
        productPage.chooseProcessorByVisibleText("2.5 GHz Intel Pentium Dual-Core E2200 [+$15.00]");
        productPage.addToCart();
        productPage.openCartFromNotification();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isLoaded(), "Cart page should be loaded");
        cartPage.acceptTerms();
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(checkoutPage.isLoaded(), "Checkout page should be loaded");
        checkoutPage.continueBilling();
        checkoutPage.continueShipping();
        checkoutPage.continueShippingMethod();
        checkoutPage.continuePaymentMethod();
        checkoutPage.continuePaymentInfo();
        checkoutPage.confirmOrder();
        Assert.assertTrue(checkoutPage.waitForOrderConfirmation(), "Order should be confirmed");
    }
}


