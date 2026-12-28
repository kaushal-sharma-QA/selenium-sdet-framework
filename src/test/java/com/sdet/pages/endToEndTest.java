package com.sdet.pages;

import com.sdet.base.baseTest;
import com.sdet.utils.testDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class endToEndTest extends baseTest {

    @Test(groups = {"regression","smoke"},priority = 1)
    public void fullLoginLogoutFlow()
    {
        System.out.println("01: First Test Case . ");
        System.out.println(" Test case : full login logout flow test ");
        loginPage Loginpage = new loginPage(driver);

        Loginpage.open();

        // assert- 01.
        Assert.assertTrue(Loginpage.isOnLoginPage(),"its seems login not happened properly");

        System.out.println(" Login Page Opened. ");

        dashboardPage Dashboardpage = Loginpage.loginAs(testDataProvider.valid_user,testDataProvider.valid_password);
        // assert- 02
        Assert.assertTrue(Dashboardpage.isLoggedIn(),"login failed - not on Dashboard");

        System.out.println(" Heading is : "+Dashboardpage.getHeadingText());

        loginPage Loginpageafterlogout = Dashboardpage.logout();
        //assert- 03
        Assert.assertTrue(Loginpageafterlogout.isOnLoginPage(),"Not on Login page after Logout .");

        System.out.println(" on Login Page - after logout page");

        System.out.println(" full flow of login test passed. ");

    }

    @Test(groups = {"regression"},priority = 2)
    public void failThenSucceedLogin()
    {
        System.out.println("02: Second Test Case .");
        System.out.println(" Test case : Failed then Login Test");

        loginPage Loginpage = new loginPage(driver);

        Loginpage.open();

        loginPage Stillonloginpage = Loginpage.failedLogin(testDataProvider.invalid_user,testDataProvider.invalid_password);
        //assert -04
        Assert.assertTrue(Stillonloginpage.isOnLoginPage(),"logout is not happened Properly");

        //assert -05
        Assert.assertTrue(Stillonloginpage.isErrorDisplayed()," Error not shown for invalid Username ");

        //assert -06

        Assert.assertTrue(Stillonloginpage.getErrorMessage().contains("invalid"),"Error Text is Wrong "+Stillonloginpage.getErrorMessage());

        System.out.println(" Test Failed : Error message Shown : "+ Stillonloginpage.getErrorMessage());
    }
    @Test(groups = {"regression"},priority = 3)
    public void verifyAllErrorsScenario()
    {
        System.out.println("03: Third Test case");
        System.out.println(" Test case : Verify All Error Scenarios .");

        SoftAssert sa = new SoftAssert();

        loginPage Loginpage = new loginPage(driver);

        // scenario - invalid username

        Loginpage.open();

        loginPage Loginafterinvaliduser = Loginpage.failedLogin(testDataProvider.invalid_user,testDataProvider.valid_password);

        //assert- 07
        sa.assertTrue(Loginafterinvaliduser.isErrorDisplayed()," Error not Displayed for Invalid User.");

        System.out.println(" Invalid Username error : "+Loginafterinvaliduser.getErrorMessage());
        // scenario - invalid password
        Loginpage.open();
        loginPage Loginafterinvalidpassword = Loginpage.failedLogin(testDataProvider.valid_user,testDataProvider.invalid_password);

        //assert -08
        sa.assertTrue(Loginafterinvalidpassword.isErrorDisplayed(),"Error message in not displayed for Invalid password");

        System.out.println(" Invalid Password Error : "+Loginafterinvalidpassword.getErrorMessage());

        // scenario - Empty username .

        Loginpage.open();
        loginPage Afteremptyuser = Loginpage.failedLogin(testDataProvider.empty_String,testDataProvider.valid_password);
        //assert -09
        sa.assertTrue(Afteremptyuser.isErrorDisplayed(),"Error is not displaying for Empty Username");

        System.out.println(" Error is shown for Empty Username : "+Afteremptyuser.getErrorMessage());

        sa.assertAll();
        System.out.println(" Verify all error scenario test case passed .");
    }
    @Test(groups = {"regression", "smoke"},priority = 4)
    public void herokuLoginLogoutFlowTest()
    {
        System.out.println("04 : fourth Test case");
        System.out.println(" Test case : Heroku application Login and Logout Flow Test");

        formPage Formpage = new formPage(driver);
        Formpage.open();
        System.out.println(" formpage is opened .");
        // assert - 10
        Assert.assertTrue(Formpage.isOnLoginPage(),"Not on heroku app login page. ");
        System.out.println(" Heroku App Login Form Page opened.");

        secureFormPage Secureformpage = Formpage.successLogin(testDataProvider.heroku_valid_user,testDataProvider.heroku_valid_password);

        //assert- 11
        Assert.assertTrue(Secureformpage.isOnSecureArea()," Not on Secure page after login.");
        //assert - 12
        Assert.assertTrue(Secureformpage.isFlashMessageDisplayed()," Flash Message is not visible.");

        System.out.println(" --- on Secure page --- " );

        System.out.println(" flash message is : " +Secureformpage.getflashMessage());
        //System.out.println(" Heading is : "+ Secureformpage.getHeadingText());

        formPage Backtoform = Secureformpage.logoutPage();

        //assert - 13

        Assert.assertTrue(Backtoform.isOnLoginPage(),"Logout not happened properly");

        System.out.println(" Logged out - backed to Login page");

        System.out.println(" Heroku Login and logout flow test passed" );

    }

    @Test(groups = {"regresion"},priority = 5)
    public void herokuinvalidloginform()
    {
        System.out.println("05 : Fifth Test Case");
        System.out.println(" Test case : Invalid login test for heroku application. ");

        formPage Formpage = new formPage(driver);

        Formpage.open();

        formPage stillonformpage = Formpage.loginExpectingFailure(testDataProvider.heroku_invalid_user,testDataProvider.heroku_invalid_password);

        //assert - 14
        System.out.println(Formpage.getErrorFlashMessage());
        Assert.assertTrue(stillonformpage.isErrorDisplayed(),"Flash Message is not Visible for Invalid User .");

        //assert -15
        System.out.println("on line 162");
        //System.out.println(stillonformpage.getErrorFlashMessage());
        Assert.assertTrue(stillonformpage.getErrorFlashMessage().contains("invalid"),"wrong flash Text :"+stillonformpage.getErrorFlashMessage());

        System.out.println(" Invalid login User Text shown :"+stillonformpage.getErrorFlashMessage());

        System.out.println(" Heroku Invalid Username test passed : ");
    }
    @Test(groups = {"regression"},priority = 6)

    public void multiSiteLoginVerification()
    {
        System.out.println("06 : Sixth Test case");
        System.out.println("test case : multi site Verification flow .");

        SoftAssert sa = new SoftAssert();
        loginPage Loginpage = new loginPage(driver);
        Loginpage.open();
        dashboardPage Dashboardpage = Loginpage.loginAs(testDataProvider.valid_user,testDataProvider.valid_password);
        //assert -16
        sa.assertTrue(Dashboardpage.isLoggedIn(),"Site 1 (practicemocktest) login Test failed . ");

        System.out.println(" Site 1 Login Test Verified ");

        Dashboardpage.logout();

        formPage Formpage = new formPage(driver);

        Formpage.open();

        secureFormPage Secureformpage = Formpage.successLogin(testDataProvider.heroku_valid_user,testDataProvider.heroku_valid_password);

        sa.assertTrue(Secureformpage.isOnSecureArea()," site 2(Heroku) Login Test failed");

        System.out.println(" Site 2 Login Test verified");

        Secureformpage.logoutPage();

        sa.assertAll();
        System.out.println(" Login to Mutlisite verification Passed ");

    }



}
