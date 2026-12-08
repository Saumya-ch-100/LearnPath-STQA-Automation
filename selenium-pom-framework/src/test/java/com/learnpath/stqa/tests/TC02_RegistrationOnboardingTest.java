package com.learnpath.stqa.tests;

import com.learnpath.stqa.base.BaseTest;
import com.learnpath.stqa.pages.DashboardPage;
import com.learnpath.stqa.pages.OnboardingPage;
import com.learnpath.stqa.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-02: Verify new learner registration and 4-step onboarding setup flow.
 */
public class TC02_RegistrationOnboardingTest extends BaseTest {

    @Test(description = "Verify new learner registration and 4-step onboarding setup flow")
    public void testLearnerRegistrationAndOnboarding() {
        String uniqueEmail = "stqa_reg_" + System.currentTimeMillis() + "@test.com";

        RegisterPage registerPage = new RegisterPage(getDriver()).open(baseUrl);
        OnboardingPage onboardingPage = registerPage.registerLearner("STQA Learner", uniqueEmail, "TestPass@123");
        Assert.assertTrue(onboardingPage.isLoaded(), "New user should land on 4-step onboarding");

        DashboardPage dashboard = onboardingPage.completeFourStepOnboarding();
        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Completed onboarding should redirect to /dashboard");
        log.info("Verified registration + 4-step onboarding for {}", uniqueEmail);
    }
}
