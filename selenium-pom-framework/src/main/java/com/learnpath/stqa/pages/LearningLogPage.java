package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Learning Log (/logs) and AddLogModal.
 */
public class LearningLogPage extends BasePage {
    private final By heading = By.xpath("//h1[contains(.,'Learning Log')]");
    private final By emptyLogBtn = By.xpath("//button[contains(.,'Log Your First Session')]");
    private final By addLogBtn = By.xpath("//button[contains(.,'Add Log Entry')]");
    private final By skillSelect = By.xpath("//label[contains(.,'Skill')]/following-sibling::select");
    private final By durationInput = By.cssSelector("input[type='number']");
    private final By notesTextarea = By.cssSelector("textarea");
    private final By saveLogBtn = By.xpath("//button[contains(.,'Save Log Entry')]");

    public LearningLogPage(WebDriver driver) {
        super(driver);
    }

    public LearningLogPage waitLoaded() {
        waitVisible(heading);
        return this;
    }

    public void addLogEntry(int durationMinutes, String notes) {
        log.info("Creating learning log entry ({} min): {}", durationMinutes, notes);
        if (isDisplayed(emptyLogBtn)) {
            click(emptyLogBtn);
        } else {
            click(addLogBtn);
        }
        // Wait for skills options to populate in dropdown (>1 option)
        wait.until(d -> d.findElements(By.cssSelector("select option")).size() > 1);
        selectByIndex(skillSelect, 1);
        type(durationInput, String.valueOf(durationMinutes));
        type(notesTextarea, notes);
        click(saveLogBtn);
        waitVisible(By.xpath("//p[contains(.,'" + notes + "')]"));
    }

    public boolean isLogNotesVisible(String notes) {
        return isDisplayed(By.xpath("//p[contains(.,'" + notes + "')]"));
    }
}
