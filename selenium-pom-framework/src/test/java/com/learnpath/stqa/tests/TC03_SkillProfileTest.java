package com.learnpath.stqa.tests;

import com.learnpath.stqa.base.BaseTest;
import com.learnpath.stqa.pages.DashboardPage;
import com.learnpath.stqa.pages.LoginPage;
import com.learnpath.stqa.pages.SkillsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-03: Add a new skill with proficiency levels and remove it on Skill Profile.
 */
public class TC03_SkillProfileTest extends BaseTest {

    @Test(description = "Add a new skill with proficiency levels and remove it on Skill Profile")
    public void testAddAndDeleteUserSkill() {
        String[] learner = provisionLearnerUser("tc03");
        new LoginPage(getDriver()).open(baseUrl).loginAs(learner[1], learner[2]);

        DashboardPage dashboard = new DashboardPage(getDriver());
        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard should be visible");

        SkillsPage skillsPage = dashboard.goToSkills().waitLoaded();
        skillsPage.addSkill("React", "beginner", "advanced");
        Assert.assertTrue(skillsPage.isSkillPresent("React"), "React skill card should be displayed after adding");

        // Reload page to verify MongoDB persistence
        getDriver().navigate().refresh();
        skillsPage.waitLoaded();
        Assert.assertTrue(skillsPage.isSkillPresent("React"), "React skill must persist after refresh");

        skillsPage.deleteSkill("React");
        Assert.assertFalse(skillsPage.isSkillPresent("React"), "React skill should be removed after delete");
        log.info("Verified full Skill Profile add/persist/delete flow");
    }
}
