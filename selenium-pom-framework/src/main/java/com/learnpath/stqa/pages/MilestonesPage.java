package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Milestones (/milestones) and AddMilestoneModal.
 */
public class MilestonesPage extends BasePage {
    private final By heading = By.xpath("//h1[contains(.,'Milestones')]");
    private final By emptyCreateBtn = By.xpath("//button[contains(.,'Create Your First Milestone')]");
    private final By addMilestoneBtn = By.xpath("//button[contains(.,'Add Milestone')]");
    private final By titleInput = By.cssSelector("input[placeholder*='Complete React Course']");
    private final By descriptionTextarea = By.cssSelector("textarea");
    private final By createMilestoneBtn = By.xpath("//button[contains(.,'Create Milestone')]");

    public MilestonesPage(WebDriver driver) {
        super(driver);
    }

    public MilestonesPage waitLoaded() {
        waitVisible(heading);
        return this;
    }

    public void createMilestone(String title, String description) {
        log.info("Creating milestone '{}'", title);
        if (isDisplayed(emptyCreateBtn)) {
            click(emptyCreateBtn);
        } else {
            click(addMilestoneBtn);
        }
        type(titleInput, title);
        type(descriptionTextarea, description);
        click(createMilestoneBtn);
        waitVisible(By.xpath("//h3[text()='" + title + "']"));
    }

    public void markMilestoneComplete(String title) {
        log.info("Marking milestone '{}' as complete", title);
        By completeBtn = By.xpath("//h3[text()='" + title + "']/ancestor::div[contains(@class,'rounded-2xl')][1]//button[contains(.,'Mark as Complete')]");
        click(completeBtn);
        By completedBadge = By.xpath("//h3[text()='" + title + "']/ancestor::div[contains(@class,'rounded-2xl')][1]//span[contains(.,'Completed')]");
        waitVisible(completedBadge);
    }

    public boolean isMilestoneCompleted(String title) {
        By completedBadge = By.xpath("//h3[text()='" + title + "']/ancestor::div[contains(@class,'rounded-2xl')][1]//span[contains(.,'Completed')]");
        return isDisplayed(completedBadge);
    }
}
