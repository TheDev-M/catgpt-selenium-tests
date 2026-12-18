package com.codecool.catgpt.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By USERNAME_INPUT = By.id("login-username");
    private static final By PASSWORD_INPUT = By.id("login-password");
    private static final By LOGIN_BUTTON = By.id("login-submit");
    private static final By ERROR_MESSAGE = By.id("login-error");
    private static final By SIGNUP_LINK = By.id("login-signup-link");
    // The login <h1> has no id in the app, so it is located by its class.
    private static final By TITLE_HEADING = By.cssSelector("h1.card-title");
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String url) {
        driver.get(url);
        waitForPageLoad();
    }

    public void waitForPageLoad() {
        waitForElementVisible(USERNAME_INPUT);
        waitForElementVisible(PASSWORD_INPUT);
        waitForElementVisible(LOGIN_BUTTON);
    }

    public void enterUsername(String username) {
        typeText(USERNAME_INPUT, username);
    }

    public void enterPassword(String password) {
        typeText(PASSWORD_INPUT, password);
    }

    public void clickLogin() {
        clickElement(LOGIN_BUTTON);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Logs in and waits until the app has left the login page, so the auth token
     * is saved before the test navigates anywhere else with driver.get().
     */
    public void loginAndWaitForRedirect(String username, String password) {
        login(username, password);
        wait.until(d -> !d.getCurrentUrl().contains("/login"));
    }

    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(ERROR_MESSAGE);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public void clickSignupLink() {
        clickElement(SIGNUP_LINK);
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(LOGIN_BUTTON).isEnabled();
    }

    public boolean isTitleDisplayed() {
        return isElementDisplayed(TITLE_HEADING);
    }

    public String getTitleText() {
        return getText(TITLE_HEADING);
    }

}
