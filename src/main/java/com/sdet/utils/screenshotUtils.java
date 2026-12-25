package com.sdet.utils;

import com.aventstack.extentreports.utils.FileUtil;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class screenshotUtils {

    private static final String screebshotdir = System.getProperty("user.dir") + "/test-output/screenshots/";

    public static String captureScreenshot(WebDriver driver , String testname)
    {
        File dir = new File(screebshotdir);
        if(!dir.exists())
        {
            dir.mkdir();
        }
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName  = testname + "_" + timestamp + ".png";
        String filePath  = screebshotdir + fileName;

        try
        {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            File destination = new File(filePath);
            FileUtils.copyFile(source, destination);

            System.out.println(" Screenshot captured  and saved : " +filePath);
            return filePath;

        }
        catch (IOException e)
        {
            System.out.println(" Screenshot failed : "+e.getMessage());
            return null;
        }

    }
    public static String captureBase64Screenshot(WebDriver driver)
    {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            return ts.getScreenshotAs(OutputType.BASE64);
        }
        catch (Exception e)
        {
            System.out.println(" Base64 screenshot is failed : " +e.getMessage());
            return null;
        }

    }
    
}
