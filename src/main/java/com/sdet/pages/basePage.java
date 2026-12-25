package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

public class basePage {
    protected WebDriver driver;
    public WebDriverWait wait;

    public basePage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    protected WebElement waitForElement(By locator)
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator)
    {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void clickaction(By locator)
    {
        waitForClickable(locator).click();
    }

    public String getText(By locator)

    {
        return waitForElement(locator).getText();
    }

    protected void typeText(By locator, String text)
    {
        waitForElement(locator).sendKeys(text);
    }

    protected boolean visibility(By locator)
    {
        try
        {
            return waitForElement(locator).isDisplayed();
        }
        catch (Exception e)
        {
            return false;
        }
    }

    protected String getCurrentUrl()
    {
        return driver.getCurrentUrl();
    }


    // Action methode
    public void hoverOver(By locator)
    {
        Actions actions = new Actions(driver);
        WebElement element = waitForElement(locator);
        actions.moveToElement(element).perform();

        System.out.println(" Hovered over Element . ");

    }
    public void doubleClick(By locator)
    {
        Actions action = new Actions(driver);
        WebElement element = waitForElement(locator);
        action.doubleClick(element).perform();;

        System.out.println("Double click action is performed. ");
    }
    public void rightClick(By locator)
    {
        Actions action = new Actions(driver);
        WebElement element = waitForElement(locator);
        action.contextClick(element).perform();

        System.out.println(" Right click or COntext click is performed .");
    }
    public void hoverAndClick(By hoverlocator, By clicklocator)
    {
        Actions action = new Actions(driver);
        WebElement hoverelement = waitForElement(hoverlocator);
        action.moveToElement(hoverelement).pause(Duration.ofMillis(300)).perform();
        clickaction(clicklocator);
        System.out.println("Hover and click os comepleted ." );
    }

    public void dragAndDrop(By sourcelocator, By targetlocator)
    {
        Actions actions = new Actions(driver);
        WebElement source = waitForElement(sourcelocator);
        WebElement target = waitForElement(targetlocator);
        actions.dragAndDrop(source,target).perform();

        System.out.println(" Drage and drop action is performed. ");
    }

}


