package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // signup elements
    @FindBy(xpath = "//h2[normalize-space()='New User Signup!']")
    WebElement logoNewUser;

    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement txtName;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement txtSignupEmail;

    @FindBy(xpath = "//button[normalize-space()='Signup']")
    WebElement btnSignup;

    public boolean isLogoNewUserPresent(){
        return logoNewUser.isDisplayed();
    }
    
    public void enterName(String name){
        System.out.println(name);
        txtName.sendKeys(name);
    }

    public void enterSignupEmail(String email){
        txtSignupEmail.sendKeys(email);
    }

    public void clickSignupBtn(){
        btnSignup.click();
    }
}
