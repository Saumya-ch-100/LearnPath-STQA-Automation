package com.learnpath.stqa.tests;

import com.learnpath.stqa.base.BaseTest;
import com.learnpath.stqa.pages.AdminSkillsPage;
import com.learnpath.stqa.pages.LoginPage;
import com.learnpath.stqa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-06: Authenticate as Admin and create a new skill in Admin Skills catalog.
 */
public class TC06_AdminSkillsCatalogTest extends BaseTest {

    @Test(description = "Authenticate as Admin and create a new skill in Admin Skills catalog")
    public void testAdminCreateSkillCatalogEntry() {
        String adminEmail = ConfigReader.get("adminEmail");
        String adminPassword = ConfigReader.get("adminPassword");
        ensureUserOnboardingSkipped(adminEmail, adminPassword);

        new LoginPage(getDriver())
                .open(baseUrl)
                .loginAs(adminEmail, adminPassword);

        AdminSkillsPage adminPage = new AdminSkillsPage(getDriver());
        Assert.assertTrue(adminPage.isAdminDashboardLoaded(), "Admin user should land on /admin dashboard");

        adminPage.navigateToSkillsCatalog();
        String skillName = "STQA_Playwright_" + System.currentTimeMillis();
        adminPage.createCatalogSkill(skillName, "Tools", "Automated browser testing skill added by STQA suite");
        adminPage.searchCatalogSkill(skillName);
        Assert.assertTrue(adminPage.isSkillInCatalog(skillName), "Newly created skill should be searchable in catalog");
        log.info("Verified Admin login and catalog skill creation: {}", skillName);
    }
}
