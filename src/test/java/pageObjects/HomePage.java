package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    
    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    WebElement signupLoginBtn;

    public void clickSignupLogin(){
        signupLoginBtn.click();
    }
}
