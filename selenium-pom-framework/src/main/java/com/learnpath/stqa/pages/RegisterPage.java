package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for LearnPath Registration (/register).
 */
public class RegisterPage extends BasePage {
    private final By heading = By.xpath("//h2[contains(.,'Create an account')]");
    private final By learnerRoleBtn = By.xpath("//button[.//h4[text()='Learner']]");
    private final By fullNameInput = By.cssSelector("input[placeholder='John Doe']");
    private final By emailInput = By.cssSelector("input[type='email']");
    private final By genderSelect = By.cssSelector("select");
    private final By passwordInputs = By.cssSelector("input[type='password']");
    private final By createAccountBtn = By.xpath("//button[@type='submit' and contains(.,'Create Account')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open(String baseUrl) {
        driver.get(baseUrl + "/register");
        waitVisible(heading);
        log.info("Opened Register page");
        return this;
    }

    public OnboardingPage registerLearner(String name, String email, String password) {
        log.info("Registering new learner: {}", email);
        click(learnerRoleBtn);
        type(fullNameInput, name);
        type(emailInput, email);
        selectByVisibleText(genderSelect, "Prefer not to say");
        var pwFields = driver.findElements(passwordInputs);
        pwFields.get(0).clear();
        pwFields.get(0).sendKeys(password);
        pwFields.get(1).clear();
        pwFields.get(1).sendKeys(password);
        click(createAccountBtn);
        waitForUrlContains("/onboarding");
        return new OnboardingPage(driver);
    }
}
