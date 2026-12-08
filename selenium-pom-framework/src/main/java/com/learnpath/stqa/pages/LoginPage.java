package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for LearnPath Login (/login).
 */
public class LoginPage extends BasePage {
    private final By heading = By.xpath("//h2[contains(.,'Welcome back')]");
    private final By emailInput = By.cssSelector("input[type='email']");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By signInButton = By.xpath("//button[@type='submit' and contains(.,'Sign In')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "/login");
        waitVisible(heading);
        log.info("Opened Login page");
        return this;
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(heading) && isDisplayed(emailInput);
    }

    public void loginAs(String email, String password) {
        log.info("Attempting login for {}", email);
        type(emailInput, email);
        type(passwordInput, password);
        click(signInButton);
    }
}
