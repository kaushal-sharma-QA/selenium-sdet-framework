package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class dashboardPage extends basePage{

    private final By pageHeading = By.className("post-title");
    private final By logoutButton = By.linkText("Log out");

    public dashboardPage(WebDriver driver)
    {
        super(driver);
    }

    public boolean isLoggedIn()
    {
        return getCurrentUrl().contains("logged-in-successfully");
    }

    public String getHeadingText()
    {
        return getText(pageHeading);
    }
    public boolean isHeadingDisplayed()
    {
        return visibility(pageHeading);
    }
    public loginPage logout()
    {
        clickaction(logoutButton);
        return new loginPage(driver);
    }


}
