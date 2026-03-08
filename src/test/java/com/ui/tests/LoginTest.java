package com.ui.tests;

import static com.constants.Browser.*;
import com.pageObjects.HomePage;
import static org.testng.Assert.*;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class LoginTest {
    HomePage homePage;
    @BeforeTest(description = "To Open the Home Page")
    public void setUp(){
        homePage=new HomePage(CHROME);
    }

    @Test(description ="Verifies with the valid user",groups={"e2e","sanity"})
    public void LoginTest(){
        //Launch or create the browser session

        assertEquals(homePage.OpenLoginPage().doLoginWith("nejirer575@exitings.com","Password@1").getUserName(),"Anshu Sharma");

    }
}
