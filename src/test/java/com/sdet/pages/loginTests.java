package com.sdet.pages;

import com.sdet.base.baseTest;
import com.sdet.pages.dashboardPage;
import com.sdet.pages.loginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class loginTests extends baseTest {

    // Page objects declared at class level
    loginPage     loginPage;
    dashboardPage dashboardPage;



    private static final String LOGIN_URL =
            "https://practicetestautomation.com/practice-test-login/";

    // Initialize page objects before each test
    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        System.out.println("BASE DRIVER = " + driver);
        driver.get(LOGIN_URL);
        loginPage = new loginPage(driver);
    }

    // ---- Test 1 — Valid Login ----
    @Test(groups = {"smoke", "regression"}, priority = 1)
    public void validLoginTest() {
        System.out.println("Running: validLoginTest");

        // Action — using page object methods
        loginPage.loginAs("student", "Password123");

        // Initialize dashboard page after login
        dashboardPage = new dashboardPage(driver);

        // Assert
        Assert.assertTrue(
                dashboardPage.isLoggedIn(),
                "User not logged in — URL: " + driver.getCurrentUrl()
        );
        Assert.assertTrue(
                dashboardPage.isHeadingDisplayed(),
                "Dashboard heading not visible"
        );
        Assert.assertTrue(
                dashboardPage.getHeadingText().contains("Logged In Successfully"),
                "Heading text incorrect: " + dashboardPage.getHeadingText()
        );

        System.out.println("✅ Valid login — heading: "
                + dashboardPage.getHeadingText());
    }

    // ---- Test 2 — Invalid Username ----
    @Test(groups = {"regression"}, priority = 2)
    public void invalidUsernameTest() {
        System.out.println("Running: invalidUsernameTest");

        loginPage.loginAs("wrongUser", "Password123");

        Assert.assertTrue(
                loginPage.isErrorDisplayed(),
                "Error message not shown for invalid username"
        );
        Assert.assertTrue(
                loginPage.getErrorMessage().contains("invalid"),
                "Error text incorrect: " + loginPage.getErrorMessage()
        );

        System.out.println("✅ Invalid username — error: "
                + loginPage.getErrorMessage());
    }

    // ---- Test 3 — Invalid Password ----
    @Test(groups = {"regression"}, priority = 3)
    public void invalidPasswordTest() {
        System.out.println("Running: invalidPasswordTest");

        loginPage.loginAs("student", "wrongPassword");

        Assert.assertTrue(
                loginPage.isErrorDisplayed(),
                "Error message not shown for invalid password"
        );
        Assert.assertTrue(
                loginPage.getErrorMessage().contains("invalid"),
                "Error text incorrect: " + loginPage.getErrorMessage()
        );

        System.out.println("✅ Invalid password — error: "
                + loginPage.getErrorMessage());
    }

    // ---- Test 4 — Empty Username ----
    @Test(groups = {"regression"}, priority = 4)
    public void emptyUsernameTest() {
        System.out.println("Running: emptyUsernameTest");

        loginPage.loginAs("", "Password123");

        Assert.assertTrue(
                loginPage.isErrorDisplayed(),
                "Error not shown for empty username"
        );

        System.out.println("✅ Empty username — error: "
                + loginPage.getErrorMessage());
    }

    // ---- Test 5 — Verify Page Title ----
    @Test(groups = {"smoke"}, priority = 5)
    public void verifyLoginPageTitle() {
        System.out.println("Running: verifyLoginPageTitle");

        Assert.assertTrue(
                loginPage.isOnLoginPage(),
                "Not on login page"
        );

        System.out.println("✅ Login page URL verified: "
                + driver.getCurrentUrl());
    }

    // ---- Test 6 — Logout Flow ----
    @Test(groups = {"regression"}, priority = 6)
    public void logoutTest() {
        System.out.println("Running: logoutTest");

        // Login first
        loginPage.loginAs("student", "Password123");
        dashboardPage = new dashboardPage(driver);

        Assert.assertTrue(dashboardPage.isLoggedIn(),
                "Login failed — cannot test logout");

        // Logout — returns LoginPage object
        loginPage loginPageAfterLogout = dashboardPage.logout();

        // Verify back on login page
        Assert.assertTrue(
                loginPageAfterLogout.isOnLoginPage(),
                "Not on login page after logout"
        );

        System.out.println("✅ Logout successful — back on login page");
    }

    // ---- Test 7 — Full Flow with SoftAssert ----
    @Test(groups = {"regression"}, priority = 7)
    public void fullLoginFlowWithSoftAssert() {
        System.out.println("Running: fullLoginFlowWithSoftAssert");

        SoftAssert sa = new SoftAssert();

        loginPage.loginAs("student", "Password123");
        dashboardPage = new dashboardPage(driver);

        // Multiple assertions — all run even if one fails
        sa.assertTrue(
                dashboardPage.isLoggedIn(),
                "Not logged in"
        );
        sa.assertTrue(
                dashboardPage.isHeadingDisplayed(),
                "Heading not visible"
        );
        sa.assertTrue(
                dashboardPage.getHeadingText().contains("Logged In Successfully"),
                "Wrong heading: " + dashboardPage.getHeadingText()
        );
        sa.assertFalse(
                dashboardPage.getHeadingText().isEmpty(),
                "Heading is empty"
        );

        sa.assertAll(); // MUST be called
        System.out.println("✅ Full flow soft assert — all checks passed");
    }
}
