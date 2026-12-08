package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Learner Dashboard (/dashboard) and shared Sidebar navigation.
 */
public class DashboardPage extends BasePage {
    private final By skillsNavLink = By.xpath("//nav//a[@href='/skills']");
    private final By logsNavLink = By.xpath("//nav//a[@href='/logs']");
    private final By milestonesNavLink = By.xpath("//nav//a[@href='/milestones']");
    private final By resourcesNavLink = By.xpath("//nav//a[@href='/resources']");
    private final By streakBadge = By.xpath("//button[@title='Your learning streak']");
    private final By logoutButton = By.xpath("//button[@title='Logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardDisplayed() {
        waitForUrlContains("/dashboard");
        return isDisplayed(skillsNavLink) && isDisplayed(streakBadge);
    }

    public SkillsPage goToSkills() {
        click(skillsNavLink);
        waitForUrlContains("/skills");
        return new SkillsPage(driver);
    }

    public LearningLogPage goToLogs() {
        click(logsNavLink);
        waitForUrlContains("/logs");
        return new LearningLogPage(driver);
    }

    public MilestonesPage goToMilestones() {
        click(milestonesNavLink);
        waitForUrlContains("/milestones");
        return new MilestonesPage(driver);
    }

    public void logout() {
        click(logoutButton);
        waitForUrlContains("/login");
    }
}
