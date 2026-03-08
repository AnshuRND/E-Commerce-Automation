package com.pageObjects;

import com.constants.Browser;
import static com.constants.Enviornment.*;
import com.utilities.BrowserUtility;
import static com.utilities.PropertiesUtil.*;
import org.openqa.selenium.By;


public final  class HomePage extends BrowserUtility {

 private static final  By SIGN_IN_LINK_LOCATOR= By.xpath("//a[contains(text(),'Sign')]");

 public HomePage(Browser browser) {
  super(browser);//to call parent class constructor from the child class constructor
OpenWebApplication(readProperty(QA,"URL"));
 }


 //in PAge Object Design- Page function can't have void return type - create return type based on landing or connected page
 public LoginPage OpenLoginPage(){ //Page function
  ClickOn(SIGN_IN_LINK_LOCATOR);
  LoginPage loginPage=new LoginPage(getDriver());
  return loginPage;
 }

}
