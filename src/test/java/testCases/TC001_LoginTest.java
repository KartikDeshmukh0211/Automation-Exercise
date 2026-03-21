package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedPage;
import pageObjects.DeleteAccountPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.SignupPage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {
    @Test
    void testLogin() throws InterruptedException{
       HomePage hp = new HomePage();
       Assert.assertTrue(hp.isGrilsImagesPresent(), "Home Page is not vissible");
       hp.clickSignupLogin();

       LoginPage lp = new LoginPage();
       Assert.assertTrue(lp.isLogoNewUserPresent(), "New User Signup! is not visible");
       lp.enterName("Kartik");
       lp.enterSignupEmail("ka7788@gmail.com");
       lp.clickSignupBtn(); 
 
       SignupPage sp = new SignupPage();
       Assert.assertTrue(sp.isLogoEnterAccInfoPresent(), "ENTER ACCOUNT INFORMATION is not visible");
       sp.selectTitle("Mr");
       sp.enterPassword("123456");
       sp.setDate("2", "January", "2005");
       sp.clickChkBox1();
       sp.clickChkBox2();
       sp.enterFirstName("Kartik");
       sp.enterLastName("Deshmukh");
       sp.enterCompany("Collegeeee");
       sp.enterAddress1("Residency");
       sp.enterAddress2("another Residency");
       sp.enterCountry("India");
       sp.enterState("Gujrat");
       sp.enterCity("Gandhinagar");
       sp.enterZipcode("784578");
       sp.enterMobileNumber("7856897845");
       sp.clickCreateAccount();

       AccountCreatedPage acp = new AccountCreatedPage();
       Assert.assertTrue(acp.getConfirmationMessage(), "ACCOUNT CREATED! is not visible");
       acp.clickContinue();

       Assert.assertTrue(hp.isLoggedInPresent(), "Logged in as username is not visible");
       hp.cliclDelete();

       DeleteAccountPage dap = new DeleteAccountPage();
       Assert.assertTrue(dap.istxtAccounDeletedPresent(), "ACCOUNT DELETED! is not visible");
       dap.clickContinue();
    }
}
