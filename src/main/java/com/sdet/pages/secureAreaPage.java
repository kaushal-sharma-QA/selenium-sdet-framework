package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class secureAreaPage extends basePage{
    private final By pageheading = By.className("post-title");
    private final By pagedetails = By.className("Post-content");
    private final By logoutbutton = By.linkText("Log out");
    private final By congratstext = By.tagName("p");

    public secureAreaPage(WebDriver driver)
    {
        super(driver);
    }

    public boolean isOnSecureArea()
    {
        return getCurrentUrl().contains("logged-in-successfully");
    }

    public String getHeadingText()
    {
        return getText(pageheading);
    }
    public boolean isHeadingVisible()
    {
        return visibility(pageheading);
    }

    public String getPageDetails()
    {
        return getText(pagedetails);
    }

    public boolean isCongratMessageDisplayed()
    {
        return visibility(congratstext);
    }

    public String getCongratesMessage()
    {
        return getText(congratstext);
    }

    public loginPage logout()
    {
        clickaction(logoutbutton);
        return new loginPage(driver);
    }
}
