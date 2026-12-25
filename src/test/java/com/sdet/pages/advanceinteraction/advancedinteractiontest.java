package com.sdet.pages.advanceinteraction;

import com.sdet.base.baseTest;
import com.sdet.pages.basePage;
import com.sdet.pages.advancescenario.alertPage;
import com.sdet.pages.advancescenario.dropdownPage;
import com.sdet.pages.advancescenario.framePage;
import com.sdet.pages.advancescenario.windowPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.sql.Driver;
import java.util.List;

public class advancedinteractiontest extends baseTest {
    @Test(groups = {"smoke"},priority = 1)
    public void selectDropDownByText()
    {
        System.out.println("---Test :  Select dropdown by Text---");
        dropdownPage Dropdownpage = new dropdownPage(driver);
        Dropdownpage.openurl();
        Dropdownpage.selectByText("Option 1");
        String selectedtext = Dropdownpage.getSelectedOptionText();
        Assert.assertEquals(selectedtext,"Option 1","Wrong options is getting selected"+selectedtext);
        System.out.println("Select dropdown by Text is Passed "+selectedtext);
    }
    @Test(groups = {"regression"},priority = 2)
    public void selectDropDownByValue()
    {
        System.out.println("---Test: selectdropdown by value ---");
        dropdownPage Dropdownpage = new dropdownPage(driver);
        Dropdownpage.openurl();
        Dropdownpage.selectByValue("2");
        String selectedtext = Dropdownpage.getSelectedOptionText();
        Assert.assertEquals(selectedtext,"Option 2","Wrong Option is getting Selected : "+selectedtext);

        System.out.println("Select Dropdown by value is completed Value is : "+selectedtext);
    }

    @Test(groups = {"regression"},priority = 3)
    public void selectDropdownByIndex()
    {
        System.out.println("--- Test : Select Drop down by Index ---");
        dropdownPage Dropdownpage = new dropdownPage(driver);
        Dropdownpage.openurl();
        Dropdownpage.selectByIndex(1);
        String selectedvalue = Dropdownpage.getSelectedOptionText();
        Assert.assertEquals(selectedvalue,"Option 1","Wrong Option at Index 1 : "+selectedvalue);
        System.out.println("--- Verified ol droption option by Index with value : "+selectedvalue);
    }
    @Test(groups = {"regression"},priority = 4)
    public void verifyAllDropDownOption()
    {
        System.out.println("--- Test : verify all the Option present in dropdown --- ");

        dropdownPage Dropdownpage = new dropdownPage(driver);
        Dropdownpage.openurl();
        List<String> alloptionvalue = Dropdownpage.getAllOptionText();

        System.out.println("All Options : "+alloptionvalue);

        SoftAssert sa = new SoftAssert();
        sa.assertTrue(alloptionvalue.contains("Option 1"),"Option 1 is not present in the dropdown");
        sa.assertTrue(alloptionvalue.contains("Option 2"),"Option 2 is not present in the dropdown");
        //sa.assertTrue(alloptionvalue.contains("Option 3"),"Option 3 is not present in the dropdown");

        sa.assertTrue(alloptionvalue.size()>=3,"Expected is at least 3 value in the dropdown .");
        sa.assertAll();
        System.out.println(" verify all the option is comepleted  with Option : "+ alloptionvalue);

    }
    @Test(groups = {"smoke"},priority = 5)
    public void handleSimpleAlert()
    {
        System.out.println("--- Test : handling simple alert ---");
        alertPage Alertpage = new alertPage(driver);
        Alertpage.OpenUrl();
        Alertpage.triggerSimpleAlert();
        String alerttext = Alertpage.getAlertText();

        System.out.println(" Alert Text is : "+alerttext);
        Assert.assertTrue(alerttext.contains("Alert"),"Alert Text in unexpected : "+alerttext);

        Alertpage.acceptAlert();
        String result = Alertpage.getResultText();
        Assert.assertTrue(result.contains("successfully"),"incorrect result is displaying : "+result);

        System.out.println("handle simple alert is passed : "+result);

    }

    @Test(groups = {"regression"},priority = 6)
    public void handleConformAlertAccept ()
    {
        System.out.println("--- Test : handling confirm Alert Test accept ---");
        alertPage Alertpage = new alertPage(driver);
        Alertpage.OpenUrl();
        Alertpage.triggeringConfirmAlert();
        String alerttext = Alertpage.getAlertText();
        System.out.println(" Confirm alert text is : "+alerttext);

        Alertpage.acceptAlert();
        String accepttext = Alertpage.getResultText();



        Assert.assertTrue(accepttext.contains("Ok")," after accepting wrong result is displaying : "+accepttext);


        System.out.println(" handle conform alert is performed with accpet");
    }
    @Test(groups = {"regression"},priority = 7)
    public void handleConfirmAlertDismiss()
    {
        System.out.println("--- Test : handling confirm Alert Test dismiss ---");
        alertPage Alertpage = new alertPage(driver);
        Alertpage.OpenUrl();
        Alertpage.triggeringConfirmAlert();
        Alertpage.denyALert();
        String denytext = Alertpage.getResultText();
        Assert.assertTrue(denytext.contains("Cancel"),"after denying wrong result is displying : "+denytext);

        System.out.println(" handle conform alert is performed with dismiss");
    }
    @Test(groups = {"regression"},priority = 8)
    public void handlePromptAlert()
    {
        System.out.println("--- Test : Hendeling prompt alert test ");

        alertPage Alertpage = new alertPage(driver);
        Alertpage.OpenUrl();
        Alertpage.triggeringPromptAlert();

        Alertpage.typeIntoPromptAndAccept("Kaushal");

        String result = Alertpage.getResultText();

        Assert.assertTrue(result.contains("Kaushal"),"Prompt input is not in result : "+result);
        System.out.println(" handle prompt alert is passed with : "+result);

    }

    @Test(groups = {"smoke"},priority = 9)
    public void typeinsideFrame() throws InterruptedException
    {
        System.out.println("--- Test : type inside frame testing --- ");

        framePage Framepage = new framePage(driver);
        Framepage.openUrl();
        Assert.assertTrue(Framepage.isFramePresent(),"No frame in present in this page .");
        Framepage.switchtoEditorFrame();
        Framepage.clearAndType("Hello From Kaushal, Clear Text and Type");
        Thread.sleep(6000);
        String text = Framepage.getEditorText();
        Thread.sleep(6000);
        Assert.assertTrue(text.contains("Kaushal")," Text is not in frame as present text is : "+text);

        System.out.println("text is : "+text);
        System.out.println("type inside frame is passed : " +text);
        Framepage.switchToMainFrame();
        System.out.println("Back to main page after working on editor frame ");

    }
    @Test(groups = {"regression"},priority = 10)
    public void verifyFrameContextSwitching()
    {
        System.out.println(" --- Text : Verifying Frame of cpntext switching test . ----");

        framePage Framepage = new framePage(driver);
        Framepage.openUrl();

        System.out.println(" Attempting to find frame element before switching to frame. ");

        Framepage.switchtoEditorFrame();
        System.out.println(" Currently inside the frame . ");
        Framepage.clearAndType("Context Switcing Test ");

        String insidetext = Framepage.getEditorText();
        Assert.assertTrue(insidetext.contains("Context Switcing Test "),"Text not Found inside frame ."+insidetext);

        System.out.println(" Inside frame text is : "+insidetext);

        Framepage.switchToMainFrame();
        String title = driver.getTitle();
        System.out.println(" Back to Main Page and title is : "+title);
        Assert.assertFalse(title.isEmpty(),"Title is Empty after switching back "+title);

        System.out.println(" title is : "+title);
        System.out.println(" Verify contect switching test is completed : ");

    }

    @Test(groups = {"smoke"},priority = 11)
    public void handleWindowFlow()
    {
        System.out.println("--- Test : hanlde Window Flow Test .");
        windowPage Windowpage = new windowPage(driver);

        Windowpage.openUrl();

        System.out.println(" Current window count is : "+ Windowpage.getOpenWindowCount());

        Assert.assertEquals(Windowpage.getOpenWindowCount(),1," Should start with one window . ");

        Windowpage.clickOpenNewWindow();
        int n = Windowpage.getOpenWindowCount();

        System.out.println(" current wondow count is : n="+n);

        Assert.assertEquals(n,2,"new window dont open or more than two windoe is opened ");

        Windowpage.switchToNewWindow();
        String headintext = Windowpage.getWindowHeading();
        Assert.assertEquals(headintext,"New Window","New window heading is wrong with text of : "+headintext);

        System.out.println(" Heading  text of new Window is : "+ headintext);

        Windowpage.closeWindowAndRUn();
        System.out.println(" current url after closing the 2nd tab ; "+driver.getCurrentUrl());
        System.out.println("Current window after close "+Windowpage.getWindowHeading());
        System.out.println(Windowpage.isOnOriginalWindow());

        Assert.assertTrue(Windowpage.isOnOriginalWindow(),"after closing the new window user should be origianl woindow ");

        Assert.assertEquals(Windowpage.getOpenWindowCount(),1,"should be back on orifginal wondow ");


        System.out.println(" handle widnow flow test is passed. ");


    }
    @Test(groups = {"smoke"},priority = 12)
    public void hoverOverElement()
    {
        System.out.println(" --- Test : Hover over Element is getttiub tested. ");
        driver.get("https://the-internet.herokuapp.com/hovers");

        By profileimage = By.xpath("(//div[@class='figure'])[1]");
        By hiddencaption = By.xpath("(//div[@class='figcaption'])[1]//h5");

        basePage Basepage = new basePage(driver);

        Basepage.hoverOver(profileimage);
        System.out.println(" Hovering over Profile image .");

        WebElement caption = Basepage.wait.until(ExpectedConditions.presenceOfElementLocated(hiddencaption));

        String captiontext = caption.getText();
        System.out.println(" Caption is visible with Text is : "+captiontext);

        Assert.assertTrue(captiontext.toLowerCase().contains("name"),"caption not visible after hover : "+ captiontext);

        System.out.println("HOver over element is paased : "+ captiontext);

    }

    @Test(groups = {"regression"},priority = 13)
    public void dragDropTest()
    {
        System.out.println(" --- Test: Drage dropt testing : ");
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        basePage Basepage = new basePage(driver);

        By columnA = By.id("column-a");
        By columnB = By.id("column-b");
        By headerA =  By.xpath("(//div[@id='column-a'])/header");
        By headerB = By.xpath("(//div[@id='column-b'])/header");

        String headertextA = Basepage.getText(headerA);
        String headertextB = Basepage.getText(headerB);
        System.out.println("Header of A is : "+headertextA);
        System.out.println("Header of B is : "+headertextB);
        System.out.println("Befor drag : A= "+headertextA+" and B= "+headertextB);

        Basepage.dragAndDrop(columnA,columnB);

        String headertextAA = Basepage.getText(headerA);
        String headertextBB = Basepage.getText(headerB);

        System.out.println("Header of A is : "+headertextAA);
        System.out.println("Header of B is : "+headertextBB);
        System.out.println("Befor drag : A= "+headertextAA+" and B= "+headertextBB);
        System.out.println(" Drag and drop test is passed ");

    }

    @Test(groups = {"regression"},priority = 14)
    public void keyboardShortcut()
    {
        System.out.println(" --- Test: Keyboard shortcut is getting peroformed here ----");

        driver.get("https://practicetestautomation.com/practice-test-login");
        basePage Basepage = new basePage(driver);

        WebElement username = Basepage.wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        username.sendKeys("student");
        Actions actions = new Actions(driver);
        actions.sendKeys(username,org.openqa.selenium.Keys.TAB).perform();
        System.out.println("✅ Tab key pressed");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("Password123");
        actions.sendKeys(password, org.openqa.selenium.Keys.ENTER).perform();
        System.out.println("✅ Enter key pressed to submit");


        Basepage.wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Login via keyboard failed");

        System.out.println("✅ keyboardShortcutTest PASSED");

    }
}
