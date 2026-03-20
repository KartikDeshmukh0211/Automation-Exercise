package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {
    @Test
    void testLogin(){
       HomePage hp = new HomePage();
       hp.clickSignupLogin();
    }
}
