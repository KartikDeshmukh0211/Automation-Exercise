package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountCreatedPage extends BasePage{
    @FindBy(xpath = "//h2[@class='title text-center']")
    WebElement txtAccountCreated;

    @FindBy(xpath = "//a[normalize-space()='Continue']")
    WebElement btnContinue;

    public boolean getConfirmationMessage(){
       return txtAccountCreated.isDisplayed();
    }

    public void clickContinue(){
        btnContinue.click();
    }
}
