package com.pageObjects;

import com.utilities.BrowserUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccount extends BrowserUtility {

    private static final By USER_NAME_LOCATOR= By.xpath("//a[@title='View my customer account']//span");
    public MyAccount(WebDriver driver) {
        super(driver);
    }
    public String getUserName(){
return getVisibleText(USER_NAME_LOCATOR);
    }
}
