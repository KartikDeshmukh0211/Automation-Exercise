package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupPage extends BasePage{
    @FindBy(xpath = "//b[normalize-space()='Enter Account Information']")
    WebElement logoEnterAccInfo;

    @FindBy(className = "top")
    List<WebElement> checkboxes;
    
    @FindBy(xpath = "//input[@id='password']")
    WebElement txtPassword;

    @FindBy(xpath = "//select[@id='days']")
    WebElement allDays;

    @FindBy(xpath = "//select[@id='months']")
    WebElement allMonths;

    @FindBy(xpath = "//select[@id='years']")
    WebElement allYears;

    @FindBy(xpath = "//input[@id='optin']")
    WebElement checkbox1;

    @FindBy(xpath = "//input[@id='newsletter']")
    WebElement checkbox2;

    @FindBy(xpath = "//input[@id='first_name']")
    WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='last_name']")
    WebElement txtLastName;

    @FindBy(xpath = "//input[@id='company']")
    WebElement txtCompany;

    @FindBy(xpath = "//input[@id='address1']")
    WebElement txtAddress1;

    @FindBy(xpath = "//input[@id='address2']")
    WebElement txtAddress2;

    @FindBy(xpath = "//select[@id='country']")
    WebElement allCountries;

    @FindBy(xpath = "//input[@id='state']")
    WebElement txtState;

    @FindBy(xpath = "//input[@id='city']")
    WebElement txtCity;

    @FindBy(xpath = "//input[@id='zipcode']")
    WebElement txtZipCode;

    @FindBy(xpath = "//input[@id='mobile_number']")
    WebElement txtMobileNumber;

    @FindBy(xpath = "//button[normalize-space()='Create Account']")
    WebElement btnCreateAccount;

    public boolean isLogoEnterAccInfoPresent(){
        return logoEnterAccInfo.isDisplayed();
    }

    public void selectTitle(String title){
        if(title.equalsIgnoreCase("mr")){
            checkboxes.get(0).click();
        }else{
            checkboxes.get(1).click();
        }
    }

    public void enterPassword(String psw){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        
        txtPassword.sendKeys(psw);
    }

    public void setDate(String day, String month, String year){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        
        Select dd_day = new Select(allDays); // dropdown_day
        Select dd_month = new Select(allMonths);
        Select dd_year = new Select(allYears);

        dd_day.selectByValue(day);
        dd_month.selectByVisibleText(month);
        dd_year.selectByValue(year);
    }

    public void clickChkBox1(){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        
        checkbox1.click();
    }

    public void clickChkBox2(){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        
        checkbox2.click();
    }

    public void enterFirstName(String fname){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        
        txtFirstName.sendKeys(fname);
    }

    public void enterLastName(String lname){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtLastName.sendKeys(lname);
    }

    public void enterCompany(String company){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtCompany.sendKeys(company);
    }

    public void enterAddress1(String add1){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtAddress1.sendKeys(add1);
    }

    public void enterAddress2(String add2){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtAddress2.sendKeys(add2);
    }

    public void enterCountry(String country){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        Select cnty = new Select(allCountries);
        cnty.selectByValue(country);
    }

    public void enterState(String state){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtState.sendKeys(state);
    }

    public void enterCity(String city){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtCity.sendKeys(city);
    }

    public void enterZipcode(String code){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtZipCode.sendKeys(code);
    }

    public void enterMobileNumber(String num){
        // scroll after this section
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
        txtMobileNumber.sendKeys(num);
    }

    public void clickCreateAccount(){
        // wait.until(ExpectedConditions.elementToBeClickable(btnCreateAccount)).click();
        // btnCreateAccount.click();
        // System.out.println("button click");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(btnCreateAccount));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", btnCreateAccount);

        try {
            btnCreateAccount.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", btnCreateAccount);
        }
    }
}
