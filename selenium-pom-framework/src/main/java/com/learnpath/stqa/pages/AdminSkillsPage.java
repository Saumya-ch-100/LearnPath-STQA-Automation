package com.learnpath.stqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Admin Dashboard (/admin) and Admin Skills Catalog (/admin/skills).
 */
public class AdminSkillsPage extends BasePage {
    private final By adminDashboardHeading = By.xpath("//h1[contains(.,'Admin Dashboard')]");
    private final By manageSkillsNav = By.xpath("//nav//a[@href='/admin/skills']");
    private final By manageSkillsHeading = By.xpath("//h1[contains(.,'Manage Skills')]");
    private final By addSkillBtn = By.xpath("//button[contains(.,'Add Skill')]");
    private final By skillNameInput = By.cssSelector("input[placeholder='e.g., React.js']");
    private final By categorySelect = By.cssSelector("form select");
    private final By descriptionTextarea = By.cssSelector("form textarea");
    private final By createSkillSubmitBtn = By.xpath("//button[@type='submit' and contains(.,'Create Skill')]");
    private final By searchInput = By.cssSelector("input[placeholder='Search skills...']");

    public AdminSkillsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAdminDashboardLoaded() {
        waitForUrlContains("/admin");
        return isDisplayed(adminDashboardHeading);
    }

    public AdminSkillsPage navigateToSkillsCatalog() {
        click(manageSkillsNav);
        waitForUrlContains("/admin/skills");
        waitVisible(manageSkillsHeading);
        return this;
    }

    public void createCatalogSkill(String name, String category, String description) {
        log.info("Admin creating skill '{}' in category '{}'", name, category);
        click(addSkillBtn);
        type(skillNameInput, name);
        selectByVisibleText(categorySelect, category);
        type(descriptionTextarea, description);
        click(createSkillSubmitBtn);
        waitVisible(By.xpath("//p[text()='" + name + "']"));
    }

    public void searchCatalogSkill(String query) {
        type(searchInput, query);
    }

    public boolean isSkillInCatalog(String name) {
        return isDisplayed(By.xpath("//p[text()='" + name + "']"));
    }
}
