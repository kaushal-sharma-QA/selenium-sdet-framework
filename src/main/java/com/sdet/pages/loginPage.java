package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage extends basePage{

    private final By usernamefield = By.id("username");
    private final By passwordfield = By.id("password");
    private final By submitbutton  = By.id("submit");
    private final By errormessage  = By.id("error");

    public loginPage(WebDriver driver)
    {
        super(driver);
    }

    public void open()
    {
        driver.get("https://practicetestautomation.com/practice-test-login/");
        System.out.println(" Login Page Opened");
    }

    public void enterUsername(String userName)
    {
        typeText(usernamefield,userName);
    }
    public void enterpassword(String password)
    {
        typeText(passwordfield,password);
    }
    public void loginclick()
    {
        clickaction(submitbutton);
    }


    public dashboardPage loginAs( String username, String password)
    {
        enterUsername(username);
        enterpassword(password);
        loginclick();

        return new dashboardPage(driver);
    }

    public loginPage failedLogin(String invaliduser, String invalidPass)
    {
        enterUsername(invaliduser);
        enterpassword(invalidPass);
        loginclick();

        return this;
    }

    public boolean isErrorDisplayed()
    {
        return visibility(errormessage);
    }

    public String getErrorMessage()
    {
        return getText(errormessage);
    }

    public boolean isOnLoginPage()
    {
        return getCurrentUrl().contains("practice-test-login");
    }

}
