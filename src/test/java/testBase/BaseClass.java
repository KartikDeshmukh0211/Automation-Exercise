package testBase;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
    public static ThreadLocal<WebDriver> allDriver = new ThreadLocal<>();

    public Properties p;

    public static WebDriver getDriver(){
        return allDriver.get();
    }

    public static void setDriver(WebDriver driverInstance){
        allDriver.set(driverInstance);
    }

    @BeforeClass
    public void setup() throws IOException{
        // Loading properties....
        FileInputStream file = new FileInputStream("./src/test/resources/config.properties");
        p = new Properties();
        p.load(file);

        ChromeOptions options = new ChromeOptions();
        // options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("autofill.profile_enabled", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-ads");
        
        WebDriver driverInstace = new ChromeDriver(options);
        driverInstace.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        setDriver(driverInstace);

        getDriver().get(p.getProperty("appURL"));
        getDriver().manage().window().maximize();
    }

    // @AfterClass
    // public void tearDown(){
    //     if (getDriver() != null) {
    //         getDriver().quit();
    //         allDriver.remove();
    //     }
    // }
}
