package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;

public class BasePage {
    WebDriver driver;
    // WebDriverWait wait;

    BasePage(){
        // this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.driver = BaseClass.getDriver();
        PageFactory.initElements(driver, this);
    }
}


/*
    This base class will only contain the contstructor as this constructor is 
    common in every page object class
*/