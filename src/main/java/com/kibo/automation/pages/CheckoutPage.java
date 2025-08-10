package com.kibo.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {
    private final By checkoutSteps = By.cssSelector("div#checkout-steps, div.checkout-page");

    // Buttons for steps
    private final By billingContinue = By.cssSelector("div#billing-buttons-container input.button-1.new-address-next-step-button, div#billing-buttons-container input.button-1.payment-method-next-step-button");
    private final By shippingContinue = By.cssSelector("div#shipping-buttons-container input.button-1.new-address-next-step-button");
    private final By shippingMethodContinue = By.cssSelector("div#shipping-method-buttons-container input.button-1.shipping-method-next-step-button");
    private final By paymentMethodContinue = By.cssSelector("div#payment-method-buttons-container input.button-1.payment-method-next-step-button");
    private final By paymentInfoContinue = By.cssSelector("div#payment-info-buttons-container input.button-1.payment-info-next-step-button");
    private final By confirmOrderButton = By.cssSelector("div#confirm-order-buttons-container input.button-1.confirm-order-next-step-button");

    // Billing address form fields
    private final By billingCountry = By.cssSelector("select#BillingNewAddress_CountryId");
    private final By billingCity = By.cssSelector("input#BillingNewAddress_City");
    private final By billingAddress1 = By.cssSelector("input#BillingNewAddress_Address1");
    private final By billingZip = By.cssSelector("input#BillingNewAddress_ZipPostalCode");
    private final By billingPhone = By.cssSelector("input#BillingNewAddress_PhoneNumber");
    private final By billingForm = By.cssSelector("div#billing-new-address-form");

    // Shipping address form fields
    private final By shippingCountry = By.cssSelector("select#ShippingNewAddress_CountryId");
    private final By shippingCity = By.cssSelector("input#ShippingNewAddress_City");
    private final By shippingAddress1 = By.cssSelector("input#ShippingNewAddress_Address1");
    private final By shippingZip = By.cssSelector("input#ShippingNewAddress_ZipPostalCode");
    private final By shippingPhone = By.cssSelector("input#ShippingNewAddress_PhoneNumber");
    private final By shippingForm = By.cssSelector("div#shipping-new-address-form");

    // Order confirmation
    private final By orderCompleted = By.cssSelector("div.order-completed, .section.order-completed");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isPresent(checkoutSteps);
    }

    public void continueBilling() {
        if (isPresent(billingForm)) {
            com.kibo.automation.framework.AllureUtils.step("Fill Billing Address", driver, () -> {
                if (isPresent(billingCountry)) { click(billingCountry); }
                if (isPresent(billingCity)) { type(billingCity, "Pune"); }
                if (isPresent(billingAddress1)) { type(billingAddress1, "MG Road 1"); }
                if (isPresent(billingZip)) { type(billingZip, "411001"); }
                if (isPresent(billingPhone)) { type(billingPhone, "+9120123456"); }
            });
        }
        clickIfPresentWithStep("Continue Billing", billingContinue);
    }

    public void continueShipping() {
        if (isPresent(shippingForm)) {
            com.kibo.automation.framework.AllureUtils.step("Fill Shipping Address", driver, () -> {
                if (isPresent(shippingCountry)) { click(shippingCountry); }
                if (isPresent(shippingCity)) { type(shippingCity, "Pune"); }
                if (isPresent(shippingAddress1)) { type(shippingAddress1, "MG Road 1"); }
                if (isPresent(shippingZip)) { type(shippingZip, "411001"); }
                if (isPresent(shippingPhone)) { type(shippingPhone, "+9120123456"); }
            });
        }
        clickIfPresentWithStep("Continue Shipping", shippingContinue);
    }
    public void continueShippingMethod() { clickIfPresentWithStep("Continue Shipping Method", shippingMethodContinue); }
    public void continuePaymentMethod() { clickIfPresentWithStep("Continue Payment Method", paymentMethodContinue); }
    public void continuePaymentInfo() { clickIfPresentWithStep("Continue Payment Info", paymentInfoContinue); }
    public void confirmOrder() { clickIfPresentWithStep("Confirm Order", confirmOrderButton); }

    private void clickIfPresentWithStep(String stepName, By locator) {
        if (isPresent(locator)) {
            com.kibo.automation.framework.AllureUtils.step(stepName, driver, () -> click(locator));
        }
    }

    public boolean waitForOrderConfirmation() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(orderCompleted));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}


