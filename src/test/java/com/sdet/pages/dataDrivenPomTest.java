package com.sdet.pages;

import com.sdet.base.baseTest;
import com.sdet.utils.testDataProvider;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataDrivenPomTest extends baseTest {


    //private static final String loginurl = "https://practicetestautomation.com/practice-test-login";

    @DataProvider(name = "loginscenario")
    public Object[][] loginScenarios() {
        return testDataProvider.loginScenario();
    }

    @Test(dataProvider = "loginscenario", groups = {"regression"}, priority = 1)
    public void dataDriverLoginTest(String username, String password, boolean status, String scenario_name) {
        System.out.println(" Username : " + username);
        System.out.println("password : " + password);
        System.out.println("status : " + status);
        System.out.println("scenario name : " + scenario_name);

        loginPage Loginpage = new loginPage(driver);
        Loginpage.open();

        if (status) {
            dashboardPage Dashboardpage = Loginpage.loginAs(username, password);
            Assert.assertTrue(Dashboardpage.isLoggedIn(), " Login should pass but failed for Scenario : " + scenario_name);
            System.out.println("Passed Logged in Scenario : " + scenario_name);
        } else {
            loginPage stillonloginpage = Loginpage.failedLogin(username, password);
            Assert.assertTrue(stillonloginpage.isErrorDisplayed(), "Error should Display but didn,t display for : " + scenario_name);

            System.out.println("Paased Error shown : " + stillonloginpage.getErrorMessage() + " scenario : " + scenario_name);
        }

    }
    @DataProvider(name = "herokuLoginScenario")
    private Object[][] herokuScenarios()
    {
        return testDataProvider.herokuLoginScenario();
    }

    @Test(dataProvider = "herokuLoginScenario", groups = {"regression"}, priority = 2)
    public void herokuScnarios(String username, String password, boolean status, String scenario_name) {
        System.out.println(" Username : " + username);
        System.out.println("password : " + password);
        System.out.println("status : " + status);
        System.out.println("scenario name : " + scenario_name);

        formPage Formpage = new formPage(driver);

        Formpage.open();

        if (status) {
            secureFormPage Secureformpage = Formpage.successLogin(username, password);

            Assert.assertTrue(Secureformpage.isOnSecureArea(), "Heroku Login test should passed but failed for Scenario : " + scenario_name);

            System.out.println("Heroku Scenario Test Passed ");
        } else {
            formPage stillonformpage = Formpage.loginExpectingFailure(username, password);

            Assert.assertTrue(stillonformpage.isErrorDisplayed(), " Error message should show but didint for : " + scenario_name);

            System.out.println("Heroky Error shown and test passed. ");
        }
    }
}



