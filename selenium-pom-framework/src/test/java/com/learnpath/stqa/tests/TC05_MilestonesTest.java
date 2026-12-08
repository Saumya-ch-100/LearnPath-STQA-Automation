package com.learnpath.stqa.tests;

import com.learnpath.stqa.base.BaseTest;
import com.learnpath.stqa.pages.DashboardPage;
import com.learnpath.stqa.pages.LoginPage;
import com.learnpath.stqa.pages.MilestonesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-05: Create a learning milestone with future target date and mark it complete.
 */
public class TC05_MilestonesTest extends BaseTest {

    @Test(description = "Create a learning milestone with future target date and mark it complete")
    public void testCreateAndCompleteMilestone() {
        String[] learner = provisionLearnerUser("tc05");
        new LoginPage(getDriver()).open(baseUrl).loginAs(learner[1], learner[2]);

        DashboardPage dashboard = new DashboardPage(getDriver());
        MilestonesPage milestonesPage = dashboard.goToMilestones().waitLoaded();

        String milestoneTitle = "Master Selenium POM " + System.currentTimeMillis();
        milestonesPage.createMilestone(milestoneTitle, "Automate 6 critical end-to-end flows");
        milestonesPage.markMilestoneComplete(milestoneTitle);
        Assert.assertTrue(milestonesPage.isMilestoneCompleted(milestoneTitle), "Milestone should display Completed status");
        log.info("Verified Milestone creation and completion toggle");
    }
}
