package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class formPage extends basePage{
    public static final String  loginurl = "https://the-internet.herokuapp.com/login";
    public static final By usernamefield = By.id("username");
    public static final By passwordfield = By.id("password");
    public static final By loginButton = By.cssSelector(".fa.fa-2x.fa-sign-in");
    public static final By flashmessage = By.cssSelector(".flash.success");
    public static final By logoutbutton = By.cssSelector(".button.secondary.radius");
    public static final By successmessage = By.cssSelector(".flash.success") ;
    public static final By failedmessage = By.cssSelector(".flash.error");
    public static final By errordiv= By.id("flash");

    public formPage(WebDriver driver)
    {
        super(driver);
    }

    public void open()
    {
        driver.get(loginurl);
    }

    public void enterUsername(String heroku_user_id)
    {
        typeText(usernamefield,heroku_user_id);

    }
    public void enterPassword(String herokupassword)
    {
        typeText(passwordfield,herokupassword);
    }
    public void clickLogin()
    {
        clickaction(loginButton);
    }

    public secureFormPage successLogin(String heroku_username, String  heroku_password)
    {
        enterUsername(heroku_username);
        enterPassword(heroku_password);
        clickLogin();
        return new secureFormPage(driver);
    }

    public boolean isFalshMessageDisplayed()
    {
        return visibility(flashmessage);
    }
    public String getErrorFlashMessage()
    {
        return getText(failedmessage);
    }
    public boolean isInvalidLoginErrorDisplayed()
    {
        System.out.println(" Vsibility Test");
        return visibility(failedmessage);

    }
    public String getSuccessLoginText()
    {
        return getText(successmessage);
    }
    public String getFlashMessage()
    {
        return getText(flashmessage);
    }

    public formPage loginExpectingFailure(String heroku_invalid_username, String heroku_invalid_password)
    {
        enterUsername(heroku_invalid_username);
        enterPassword(heroku_invalid_password);
        clickLogin();
        return this;

    }

    public boolean isErrorDisplayed()
    {
        return visibility(errordiv);
    }

    public String getErrorText()
    {
        return getText(errordiv);
    }
    public void logout()
    {
        clickaction(logoutbutton);
    }

    public boolean isOnLoginPage()
    {
        return getCurrentUrl().contains("login");
    }


}
