package com.codecool.catgpt;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

/**
 * Attaches a screenshot, the current URL and the page source to the Allure report
 * when a test fails. Runs before @AfterEach, so the browser is still open.
 */
public class ScreenshotOnFailureExtension implements TestExecutionExceptionHandler {

    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
        Object instance = context.getTestInstance().orElse(null);
        if (instance instanceof BaseTest test && test.driver != null) {
            attachBrowserState(test.driver);
        }
        throw throwable;
    }

    private void attachBrowserState(WebDriver driver) {
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png", new ByteArrayInputStream(png), "png");
            Allure.addAttachment("URL on failure", driver.getCurrentUrl());
            Allure.addAttachment("Page source on failure", "text/html", driver.getPageSource(), "html");
        } catch (Exception e) {
            Allure.addAttachment("Screenshot error", String.valueOf(e));
        }
    }
}
