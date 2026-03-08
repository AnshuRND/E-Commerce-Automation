package com.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTestOld {
    public static void main(String[] args) {
        //Launch or create the browser session
        WebDriver driver=new ChromeDriver(); //WebDriver is Interface or parent class
        //BrowserUtility browserUtility =new LoginTest(driver);
        //Open the given URl or website

       // browserUtility.OpenWebApplication("http://www.automationpractice.pl/index.php?");

        //Maximize the browser window!
       // browserUtility.MaximizeWindow();


        By signInLinkLocator= By.xpath("//a[contains(text(),'Sign')]");
        //browserUtility.ClickOn(signInLinkLocator);

         //Enter Email
        By emailTxtBxLocator= By.id("email");
       // browserUtility.InputValue(emailTxtBxLocator,"nejirer575@exitings.com");


        //Enter Password
        By pwdTxtBxLocator= By.id("passwd");
       // browserUtility.InputValue(pwdTxtBxLocator,"Password1");//Password@1 -correct


        //Click on SignIn
        By signBtLocator= By.id("SubmitLogin");
       // browserUtility.ClickOn(signBtLocator);






    }
}
