package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//div[@class='item active']//img[@alt='demo website for practice']")
    WebElement girlImages;
    
    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    WebElement btnSignupLogin;

    @FindBy(xpath = "//a[normalize-space()='Logout']")
    WebElement btnLogout;

    @FindBy(xpath = "//a[normalize-space()='Delete Account']")
    WebElement btnDeleteAccount;

    @FindBy(xpath = "//li[10]//a[1]")
    WebElement btnLoggedIn;

    public boolean isGrilsImagesPresent(){
        return girlImages.isDisplayed();
    }

    public void clickSignupLogin(){
        btnSignupLogin.click();
    }

    public void cliclDelete(){
        btnDeleteAccount.click();
    }
    public boolean isLoggedInPresent(){
        return btnLoggedIn.isDisplayed();
    }
}
