package com.utilities;

import com.constants.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public abstract class BrowserUtility {

    private WebDriver driver; //instance variable -created in Heap -default value is null-



    public WebDriver getDriver() {
        return driver;
    }

    public BrowserUtility(WebDriver driver) {

        this.driver = driver;//initialize the instance variable
    }
    public BrowserUtility(Browser browserName) {
        if(browserName== Browser.CHROME){
            driver=new ChromeDriver();
        }
        else if(browserName== Browser.EDGE){
            driver=new EdgeDriver();
        }
        else if(browserName== Browser.FIREFOX){
            driver=new FirefoxDriver();
        }
    }
    public BrowserUtility(String browserName){
        if(browserName.equalsIgnoreCase("chrome")){
             driver=new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")){
             driver=new EdgeDriver();
        }
        else {
            System.err.print("Invalid Browser!! ");
        }
    }


    public void OpenWebApplication(String url){
        driver.get(url);
    }
    public void MaximizeWindow(){
        driver.manage().window().maximize();
    }
    public void ClickOn(By Locator){
        WebElement WebElement = driver.findElement(Locator);
        WebElement.click();
    }
    public void InputValue(By Locator,String value){
        WebElement WebElement = driver.findElement(Locator);
       WebElement.sendKeys(value);
    }
    public String getVisibleText(By Locator) {
        WebElement element=driver.findElement(Locator);
        return element.getText();

    }

}
