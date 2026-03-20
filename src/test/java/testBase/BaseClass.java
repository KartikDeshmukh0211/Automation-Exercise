package testBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
    public static ThreadLocal<WebDriver> allDriver = new ThreadLocal<>();

    public static WebDriver getDriver(){
        return allDriver.get();
    }

    public static void setDriver(WebDriver driverInstance){
        allDriver.set(driverInstance);
    }



    @BeforeClass
    public void setup(){
        WebDriver driverInstace = new ChromeDriver();
        setDriver(driverInstace);


        getDriver().get("https://automationexercise.com/");
        getDriver().manage().window().maximize();
    }

    @AfterClass
    public void tearDown(){
        if (getDriver() != null) {
            getDriver().quit();
            allDriver.remove();
        }
    }
}
