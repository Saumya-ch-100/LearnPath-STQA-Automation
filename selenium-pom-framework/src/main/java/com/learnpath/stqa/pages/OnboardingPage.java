package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the 4-step Learner Onboarding flow (/onboarding).
 */
public class OnboardingPage extends BasePage {
    private final By step1Heading = By.xpath("//h2[contains(.,'What interests you?')]");
    private final By webDevInterest = By.xpath("//button[.//p[text()='Web Development']]");
    private final By nextButton = By.xpath("//button[contains(.,'Next')]");
    private final By goalOption = By.xpath("//button[.//p[text()='Learn new technologies']]");
    private final By beginnerLevel = By.xpath("//button[.//h3[text()='Beginner']]");
    private final By completeSetupButton = By.xpath("//button[contains(.,'Complete Setup')]");

    public OnboardingPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(step1Heading);
    }

    public DashboardPage completeFourStepOnboarding() {
        log.info("Completing 4-step learner onboarding");
        waitVisible(step1Heading);
        click(webDevInterest);
        click(nextButton);

        waitVisible(goalOption);
        click(goalOption);
        click(nextButton);

        waitVisible(beginnerLevel);
        click(beginnerLevel);
        click(nextButton);

        waitVisible(completeSetupButton);
        click(completeSetupButton);
        waitForUrlContains("/dashboard");
        return new DashboardPage(driver);
    }
}
