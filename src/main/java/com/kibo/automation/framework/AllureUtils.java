package com.kibo.automation.framework;

import java.io.ByteArrayInputStream;
import java.util.Objects;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Allure;

public final class AllureUtils {
    private AllureUtils() {}

    public static void step(String name, WebDriver driver, Runnable action) {
        Allure.step(name, () -> {
            action.run();
            attachScreenshot(driver, name);
        });
    }

    public static void attachScreenshot(WebDriver driver, String name) {
        if (driver == null) return;
        try {
            byte[] bytes = ((TakesScreenshot) Objects.requireNonNull(driver)).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot - " + name, new ByteArrayInputStream(bytes));
        } catch (Throwable ignored) {
            // best-effort attachment; ignore failures
        }
    }
}


