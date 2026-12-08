package com.learnpath.stqa.tests;

import com.learnpath.stqa.base.BaseTest;
import com.learnpath.stqa.pages.DashboardPage;
import com.learnpath.stqa.pages.LearningLogPage;
import com.learnpath.stqa.pages.LoginPage;
import com.learnpath.stqa.pages.SkillsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-04: Create and verify a daily study log entry on Learning Log page.
 */
public class TC04_LearningLogTest extends BaseTest {

    @Test(description = "Create and verify a daily study log entry on Learning Log page")
    public void testCreateLearningLogEntry() {
        String[] learner = provisionLearnerUser("tc04");
        new LoginPage(getDriver()).open(baseUrl).loginAs(learner[1], learner[2]);

        DashboardPage dashboard = new DashboardPage(getDriver());
        SkillsPage skillsPage = dashboard.goToSkills().waitLoaded();
        skillsPage.addSkill("Machine Learning", "beginner", "intermediate");

        LearningLogPage logPage = dashboard.goToLogs().waitLoaded();
        String uniqueNotes = "Completed supervised regression lab " + System.currentTimeMillis();
        logPage.addLogEntry(90, uniqueNotes);
        Assert.assertTrue(logPage.isLogNotesVisible(uniqueNotes), "Learning log notes should appear in log feed");

        getDriver().navigate().refresh();
        logPage.waitLoaded();
        Assert.assertTrue(logPage.isLogNotesVisible(uniqueNotes), "Learning log entry must persist after refresh");
        log.info("Verified Learning Log entry creation and persistence");
    }
}
