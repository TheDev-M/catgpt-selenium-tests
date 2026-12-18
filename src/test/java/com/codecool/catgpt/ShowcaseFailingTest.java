package com.codecool.catgpt;

import com.codecool.catgpt.pages.LoginPage;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codecool.catgpt.config.TestConfig.LOGIN_URL;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Showcase only: this test FAILS ON PURPOSE.
 * <p>
 * It exists to demonstrate what a failed test looks like in the Allure report:
 * the step breakdown, the expected vs. actual diff, and the screenshot, URL and
 * page source that {@link ScreenshotOnFailureExtension} attaches on failure.
 * <p>
 * Delete this class (or add {@code @Disabled}) when you no longer need the demo.
 */
@Feature("Report showcase")
@DisplayName("Showcase: intentionally failing test")
public class ShowcaseFailingTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Login title should greet the CatGPT overlord (fails on purpose)")
    @Description("Deliberately expects the wrong login title so the report shows a real assertion failure with a screenshot.")
    public void testLoginTitleIntentionallyWrong() {
        LoginPage loginPage = new LoginPage(driver);

        Allure.step("Open the login page", () -> loginPage.navigateTo(LOGIN_URL));

        String actualTitle = Allure.step("Read the login title", loginPage::getTitleText);

        Allure.step("Check the title (wrong on purpose)", () ->
                assertEquals("All hail the CatGPT overlord", actualTitle,
                        "Intentional failure for the report showcase: the real title is different"));
    }
}
