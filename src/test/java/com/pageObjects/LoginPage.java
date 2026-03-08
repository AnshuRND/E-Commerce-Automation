package com.pageObjects;

import com.utilities.BrowserUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BrowserUtility {
    private static final By EMAIL_TEXT_BOX_LOCATOR= By.id("email");
    private static  final By PASSWORD_TEXT_BOX_LOCATOR= By.id("passwd");
    //Click on SignIn
    private  static  final By SUBMIT_BUTTON_BOX_LOCATOR= By.id("SubmitLogin");

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public MyAccount doLoginWith(String emailAddress,String Password){
        InputValue(EMAIL_TEXT_BOX_LOCATOR,emailAddress);
        InputValue(PASSWORD_TEXT_BOX_LOCATOR,Password);
        ClickOn(SUBMIT_BUTTON_BOX_LOCATOR);
        MyAccount myAccount=new MyAccount(getDriver());
        return myAccount;

    }

}
