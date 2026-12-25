package com.sdet.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class baseTest {

    protected WebDriver driver;

    @BeforeClass
    public void initiateDriver()
    {
        WebDriverManager.chromedriver().setup();
    }
    @BeforeMethod(alwaysRun = true)
    public void startBrowser()
    {
        driver = new ChromeDriver();
        //driver.manage().window().fullscreen();;
        System.out.println(driver);
        System.out.println("BASE TEST STARTED");
    }

    @AfterMethod(alwaysRun = true)
    public void terDown()
    {
        if(driver !=null)
        {
            driver.quit();
        }
    }


}
