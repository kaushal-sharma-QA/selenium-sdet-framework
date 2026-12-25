package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class secureFormPage extends basePage{


    public static final By flashmessage = By.id("flash-messages");
    public static final By headingText = By.tagName("h3"); // should be h2
    public static final By loginmessage = By.cssSelector("h4.subheader");
    public static final By logoutbutton = By.cssSelector(".button.secondary.radius");

    public secureFormPage(WebDriver driver)
    {
        super(driver);
    }

    public boolean isOnSecureArea()
    {
        System.out.println(getCurrentUrl());
        return getCurrentUrl().contains("secure");
    }
    public String getHeadingText()
    {
        return getText(headingText);
    }

    public boolean isFlashMessageDisplayed()
    {
        return visibility(flashmessage);
    }

    public String getflashMessage()
    {
        return getText(flashmessage);
    }
    public String getSuccessMessage()
    {
        return getText(loginmessage);
    }

    public boolean isOnloggedInPage()
    {
        return isFlashMessageDisplayed() && isOnSecureArea();
    }

    public formPage logoutPage()
    {
        clickaction(logoutbutton);
        return new formPage(driver);
    }
}
