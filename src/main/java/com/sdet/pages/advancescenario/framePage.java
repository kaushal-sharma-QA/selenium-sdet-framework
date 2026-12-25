package com.sdet.pages.advancescenario;

import com.sdet.pages.basePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.annotation.processing.SupportedSourceVersion;

public class framePage extends basePage {
    public framePage(WebDriver driver)
    {
        super(driver);
    }

    public String loginurl = "https://the-internet.herokuapp.com/iframe";
    private final By editorframe = By.id("mce_0_ifr");
    private final By editorbody = By.id("tinymce");

    private final By boldbutton  = By.cssSelector("button[title = 'Bold']");
    private final By italicbutton = By.cssSelector("button[aria-label='Italic']");


    public void openUrl()
    {
        driver.get(loginurl);
        System.out.println(" iframe Url is Opened Succefully. ");
    }

    public void switchtoEditorFrame()
    {
        WebElement frame = wait.until(ExpectedConditions.presenceOfElementLocated(editorframe));
        driver.switchTo().frame(frame);
        System.out.println(" Driver is Switched to editor frame succefully .");
    }
    public String getEditorText()
    {
        return getText(editorbody);
    }

    public void switchToMainFrame()
    {
        driver.switchTo().defaultContent();

        System.out.println(" Driver is Switched to main Frame .");
    }

    public void clearAndType(String text)
    {
        WebElement body = waitForElement(editorbody);
        System.out.println("Text is : "+body.getText());
        body.clear();
        System.out.println("Text is : "+body.getText());
        System.out.println("Text field is clear");
        body.click();
        body.sendKeys(text);

        System.out.println("typed into the frame with Text is : "+body.getText());

    }

    public void applyBold()
    {
        switchToMainFrame();
        clickaction(boldbutton);
        System.out.println(" Bold is applied .");
        switchtoEditorFrame();
    }
    public void applyItalic()
    {
        switchToMainFrame();
        clickaction(italicbutton);
        System.out.println(" italic text is applied .");
        switchtoEditorFrame();
    }
    public boolean isFramePresent()
    {
        return driver.findElement(editorframe).isDisplayed();
    }
}
