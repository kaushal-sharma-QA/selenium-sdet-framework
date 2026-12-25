package com.sdet.pages.advancescenario;

import com.sdet.pages.basePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class dropdownPage extends basePage {
    public static final String url = "https://the-internet.herokuapp.com/dropdown";

    private final By dropdown = By.id("dropdown");

    public dropdownPage(WebDriver driver)
    {
        super(driver);
    }
    public void openurl()
    {
        driver.get(url);
        System.out.println(" Dropdown url is opened .");
    }

    private Select getselect()
    {
        WebElement drodownvalue = waitForElement(dropdown);
        return new Select(drodownvalue);
    }

    public void selectByText(String text)
    {
        getselect().selectByVisibleText(text);

        System.out.println(" dropdown is slelected by text : "+text);
    }
    public void selectByValue( String value)
    {
        getselect().selectByValue(value);

        System.out.println(" dropdown value is slected by Value : "+value);
    }
    public void selectByIndex(int index)
    {
        getselect().selectByIndex(index);

        System.out.println("dropdown value is selected by index : "+index);
    }

    public String getSelectedOptionText()
    {
        return getselect().getFirstSelectedOption().getText();
    }

    public List<String> getAllOptionText()
    {
        List<String> text = new ArrayList<>();

        for(WebElement option : getselect().getOptions())
        {
            text.add(option.getText());
        }
        return text;
    }
    public boolean isOptionSelected(String text)
    {
        return  getSelectedOptionText().equals(text);
    }

    
}
