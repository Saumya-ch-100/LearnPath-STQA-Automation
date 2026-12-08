package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for Learner Skill Profile (/skills) and AddSkillModal.
 */
public class SkillsPage extends BasePage {
    private final By heading = By.xpath("//h1[text()='Skill Profile']");
    private final By emptyAddBtn = By.xpath("//button[contains(.,'Add Your First Skill')]");
    private final By addSkillBtn = By.xpath("//button[contains(.,'Add Skill')]");
    private final By modalSearchInput = By.cssSelector("input[placeholder='Search skills...']");
    private final By modalSubmitBtn = By.xpath("//div[contains(@class,'rounded-2xl')]//button[text()='Add Skill']");

    public SkillsPage(WebDriver driver) {
        super(driver);
    }

    public SkillsPage waitLoaded() {
        waitVisible(heading);
        return this;
    }

    public void addSkill(String skillName, String currentLevel, String targetLevel) {
        log.info("Adding skill '{}' (current={}, target={})", skillName, currentLevel, targetLevel);
        if (isDisplayed(emptyAddBtn)) {
            click(emptyAddBtn);
        } else {
            click(addSkillBtn);
        }
        type(modalSearchInput, skillName);

        By skillCardBtn = By.xpath("//button[.//p[text()='" + skillName + "']]");
        click(skillCardBtn);

        By currentBtn = By.xpath("//label[contains(.,'Current Level')]/following-sibling::div//button[normalize-space()='" + currentLevel.toLowerCase() + "']");
        By targetBtn = By.xpath("//label[contains(.,'Target Level')]/following-sibling::div//button[normalize-space()='" + targetLevel.toLowerCase() + "']");
        click(currentBtn);
        click(targetBtn);

        click(modalSubmitBtn);
        waitVisible(By.xpath("//h3[text()='" + skillName + "']"));
    }

    public boolean isSkillPresent(String skillName) {
        return isDisplayed(By.xpath("//h3[text()='" + skillName + "']"));
    }

    public void deleteSkill(String skillName) {
        log.info("Deleting skill '{}'", skillName);
        By deleteBtn = By.xpath("//h3[text()='" + skillName + "']/ancestor::div[contains(@class,'rounded-2xl')][1]//button[contains(@class,'text-danger')]");
        click(deleteBtn);
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//h3[text()='" + skillName + "']")));
    }
}
