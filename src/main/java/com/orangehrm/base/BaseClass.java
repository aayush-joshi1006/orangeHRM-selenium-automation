package com.orangehrm.base;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.LoggerManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public class BaseClass {
    public static final Logger logger = LoggerManager.getLogger(BaseClass.class);
    private static final ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
    protected static Properties props;
    //    protected static WebDriver driver;
//    private static ActionDriver actionDriver;
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    //    Props getter method
    public static Properties getProps() {
        return props;
    }

    //    Getter method for WebDriver
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            System.out.println("WebDriver is not initialized");
            throw new IllegalStateException("WebDriver is not initialized");
        }
        return driver.get();

    }

    //    Driver setter method
    public void setDriver(ThreadLocal<WebDriver> driver) {
        BaseClass.driver = driver;
    }

    //    Getter method for WebDriver
    public static ActionDriver getActionDriver() {
        if (actionDriver.get() == null) {
            System.out.println("ActionDriver is not initialized");
            throw new IllegalStateException("ActionDriver is not initialized");
        }
        return actionDriver.get();

    }

    //    load the configuration file
    @BeforeSuite
    public void loadConfig() throws IOException {

        props = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
        props.load(fis);
        logger.info("config.properties file loaded");
    }

    //    Initialize the web driver  based on browser present in config file
    private void launchBrowser() {

        String browser = props.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
//            driver = new ChromeDriver();
            driver.set(new ChromeDriver());
            logger.info("ChromeDriver instance is created");
        } else if (browser.equalsIgnoreCase("firefox")) {
//            driver = new FirefoxDriver();
            driver.set(new FirefoxDriver());
            logger.info("FirefoxDriver instance is created");
        } else if (browser.equalsIgnoreCase("edge")) {
//            driver = new EdgeDriver();
            driver.set(new EdgeDriver());
            logger.info("EdgeDriver instance is created");
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

    }

    //    Driver getter method
//    public WebDriver getDriver() {
//        return driver;
//    }

    //    Configure browser settings such as implicit wait, maximize the browser, navigate to URL
    private void configureBrowser() {
        //        Implicit Wait
        int implicitWait = Integer.parseInt(props.getProperty("implicitWait"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        //        maximize the browser
        getDriver().manage().window().maximize();

        //        navigate to URL
        try {
            getDriver().navigate().to(props.getProperty("url"));
        } catch (Exception e) {
//            throw new RuntimeException(e);
            System.out.println("Failed to navigate to the URL: " + e.getMessage());
        }
    }

    //    static wait for pause
    public void staticWait(int seconds) {
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
    }

    @BeforeMethod
    public void setup() throws IOException {
        System.out.println("Setting up WebDriver for: " + this.getClass().getSimpleName());
        launchBrowser();
        configureBrowser();
        staticWait(3);
        logger.info("WebDriver initialized and browser maximized");

//        Initialize the actionDriver only once
//        if (actionDriver == null) {
//            actionDriver = new ActionDriver(driver);
//            logger.info("ActionDriver instance is created");
//        }

//        Initialize the actionDriver for the current Thread
        actionDriver.set(new ActionDriver(getDriver()));
        logger.info("ActionDriver initialized for thread: {}", Thread.currentThread().getId());
    }

    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            try {
                getDriver().quit();
            } catch (Exception e) {
                System.out.println("Unable to quit the driver: " + e.getMessage());
            }
        }

        logger.info("WebDriver instance is closed.");
//        driver = null;
//        actionDriver = null;
        driver.remove();
        actionDriver.remove();
    }
}
