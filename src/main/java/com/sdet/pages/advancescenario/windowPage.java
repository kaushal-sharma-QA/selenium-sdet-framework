package com.sdet.pages.advancescenario;

import com.sdet.pages.basePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class windowPage extends basePage {

    public windowPage(WebDriver driver)
    {
        super(driver);
    }

    public static final String login_url = "https://the-internet.herokuapp.com/windows";

    private final By clickherelink = By.linkText("Click Here");
    private final By newwindowhandeling = By.tagName("h3");

    private String defaultwindow;
    public void openUrl()
    {
        driver.get(login_url);
        defaultwindow = driver.getWindowHandle();
        System.out.println(" Window handles url is opened successfully ");
        System.out.println("Original handles : "+defaultwindow);
    }

    public void clickOpenNewWindow()
    {
        clickaction(clickherelink);
        System.out.println(" New Window is opened successfully woth new link ");
    }

    public void switchToNewWindow()
    {
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> handles = driver.getWindowHandles();
        for(String handle : handles)
        {
            if(!handle.equals(defaultwindow))
            {
                driver.switchTo().window(handle);
                String secondwindow = driver.switchTo().window(handle).getWindowHandle();
                System.out.println(" driver is successfully changes to new window. ");
                System.out.println(" New Window is with the URL is " + getCurrentUrl());
                System.out.println(" Secong wiondow is displayign as below : "+secondwindow);
                return;
            }
        }
        throw new RuntimeException("New window does not found . ");

    }
    public String getWindowHeading()
    {
        return getText(newwindowhandeling);
    }

    public void  closeWindowAndRUn()
    {
        driver.close();
        driver.switchTo().window(defaultwindow);
        System.out.println("New Window closed and Back to Original Window. ");
        System.out.println(" original Window Handle with url is : "+getCurrentUrl());

    }
    public int getOpenWindowCount()
    {
        return driver.getWindowHandles().size();
    }
    public boolean isOnOriginalWindow()
    {
        return driver.getWindowHandle().equals(defaultwindow);
    }

}
