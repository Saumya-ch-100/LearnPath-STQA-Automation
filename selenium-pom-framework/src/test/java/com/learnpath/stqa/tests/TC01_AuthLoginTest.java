package com.learnpath.stqa.tests;

import com.learnpath.stqa.base.BaseTest;
import com.learnpath.stqa.pages.DashboardPage;
import com.learnpath.stqa.pages.LoginPage;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TC-01: Validate protected route redirect, invalid login rejection, and valid learner login.
 */
public class TC01_AuthLoginTest extends BaseTest {

    @Test(description = "Validate protected route redirect, invalid login rejection, and valid learner login")
    public void testProtectedRouteAndLoginFlow() {
        String[] learner = provisionLearnerUser("tc01");

        // 1. Unauthenticated access to /dashboard must redirect to /login
        getDriver().get(baseUrl + "/dashboard");
        LoginPage loginPage = new LoginPage(getDriver());
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Unauthenticated user should be redirected to /login");
        log.info("Verified protected route /dashboard redirects to /login");

        // 2. Invalid credentials must keep user unauthenticated on /login
        loginPage.loginAs(learner[1], "WrongPass!999");
        Assert.assertTrue(loginPage.getCurrentUrl().contains("/login"), "User should remain on /login on invalid credentials");
        Object tokenAfterFail = ((JavascriptExecutor) getDriver()).executeScript("return localStorage.getItem('token');");
        Assert.assertNull(tokenAfterFail, "JWT token must not be stored after failed login");
        log.info("Verified invalid login rejection without storing JWT token");

        // 3. Valid credentials must authenticate and load Learner Dashboard
        loginPage.open(baseUrl).loginAs(learner[1], learner[2]);
        DashboardPage dashboard = new DashboardPage(getDriver());
        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard should load after valid learner login");
        log.info("Verified valid learner login opens /dashboard");
    }
}
