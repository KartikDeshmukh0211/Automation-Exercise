package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DeleteAccountPage extends BasePage {
    @FindBy(xpath = "//b[normalize-space()='Account Deleted!']")
    WebElement txtAccountDeleted;

    @FindBy(xpath = "//a[normalize-space()='Continue']")
    WebElement btnContinue;
    
    public boolean istxtAccounDeletedPresent(){
        return txtAccountDeleted.isDisplayed();
    }

    public void clickContinue(){
        btnContinue.click();
    }
}
