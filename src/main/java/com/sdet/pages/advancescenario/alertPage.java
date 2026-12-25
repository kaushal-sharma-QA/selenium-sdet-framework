package com.sdet.pages.advancescenario;

import com.sdet.pages.basePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class alertPage extends basePage {
    public alertPage(WebDriver driver)
    {
        super(driver);
    }

    public static String login_irl = " https://the-internet.herokuapp.com/javascript_alerts";

    private final By simpleAlert = By.xpath("//button[@onclick = 'jsAlert()']");
    private final By confiralert = By.xpath("//button[@onclick = 'jsConfirm()']");
    private final By promptalert = By.xpath("//button[@onclick = 'jsPrompt()']");

    private final By resulttext = By.id("result");
    public void OpenUrl()
    {
        driver.get(login_irl);
        System.out.println(" Alert page is opened: ");
    }
    public void triggerSimpleAlert()
    {
        clickaction(simpleAlert);

        System.out.println("Simple alert is getting triggered ");
    }
    public void triggeringConfirmAlert()
    {
        clickaction(confiralert);
        System.out.println("confirm alert is getting triggered :");
    }
    public void triggeringPromptAlert()
    {
        clickaction(promptalert);
        System.out.println("Prompt aalert si getting triggered : ");
    }

    public String getAlertText()
    {
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert().getText();
    }

    public void acceptAlert()
    {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String Text = alert.getText();
        alert.accept();
        System.out.println("Alert is Accepted and Text is : "+Text);
    }

    public void denyALert()
    {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String text = alert.getText();

        alert.dismiss();
        System.out.println("Alert is Dissmissed with Text : "+text);

    }
    public String getResultText()
    {
        return getText(resulttext);
    }
    public boolean isResultVisible()
    {
        return visibility(resulttext);
    }

    public void typeIntoPromptAndAccept(String text)
    {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();

        alert.sendKeys(text);
        alert.accept();
        System.out.println("Prompt filled with Input value " +text + " and accepted ." );
    }

}
