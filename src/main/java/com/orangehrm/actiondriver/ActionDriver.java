package com.orangehrm.actiondriver;

import com.orangehrm.base.BaseClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class ActionDriver {
    public static final Logger logger = BaseClass.logger;
    private final WebDriver driver;
    private final WebDriverWait wait;

    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        int explicitWait = Integer.parseInt(BaseClass.getProps().getProperty("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        logger.info("WebDriver instance is created");
    }

    //    wait for elements to be clickable
    private void waitForElementToBeClickable(By by) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by));
        } catch (Exception e) {
            logger.error("Element is not clickable: {}", e.getMessage());
        }
    }

    //    Wait for element to be visible
    private void waitForElementToBeVisible(By by) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Exception e) {
            logger.error("Element is not visible: {}", e.getMessage());
        }
    }

    //    Method to click an element
    public void click(By by) {
        try {
            String elementDescription = getElementDescription(by);
            driver.findElement(by).click();
            logger.info("clicked an element--> {}", elementDescription);
        } catch (Exception e) {
            System.out.println("Unable to click the Element: " + e.getMessage());
            logger.error("unable to click an element");
        }
    }

    //    Method to enter text into an input field
    public void enterText(By by, String value) {
        try {
            waitForElementToBeVisible(by);
            WebElement element = driver.findElement(by);
            element.clear();
            element.sendKeys(value);
            logger.info("Entered text {} --> {}", getElementDescription(by), value);
        } catch (Exception e) {
            logger.error("Unable to enter the value in input box: {}", e.getMessage());
        }
    }

    //    Method to get text from an input field
    public String getText(By by) {
        try {
            waitForElementToBeVisible(by);
            return driver.findElement(by).getText();
        } catch (Exception e) {
            logger.error("Enable to get the text: {}", e.getMessage());
            return "";
        }
    }

    //    Method to compare texts
    public boolean compareText(By by, String expectedText) {
        try {
            waitForElementToBeVisible(by);
            String actualText = driver.findElement(by).getText();
            if (expectedText.equalsIgnoreCase(actualText)) {
                logger.info("Text are matching: {} equals {}", actualText, expectedText);
                return true;
            } else {
                logger.error("Text are not matching: {} not equals {}", actualText, expectedText);
                return false;
            }
        } catch (Exception e) {
            logger.error("Unable to compare texts: {}", e.getMessage());
        }
        return false;
    }

    //    Method to check if an element is displayed
    public boolean isDisplayed(By by) {
        try {
            waitForElementToBeVisible(by);
            logger.info("Element is displayed {}", getElementDescription(by));
            return driver.findElement(by).isDisplayed();
        } catch (Exception e) {
            logger.error("Element is not displayed: {}", e.getMessage());
            return false;
        }

    }

    //    Scroll to an element
    public void scrollToElement(By by) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(by);
            js.executeScript("arguments[0],scrollIntoView(true);", element);
        } catch (Exception e) {
            logger.error("Unable to locate element: {}", e.getMessage());
        }
    }

    //    Wait for page to load
    public void waitForPageLoad(int timeOutInSec) {
        try {
            wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> Objects.equals(((JavascriptExecutor) WebDriver)
                    .executeScript("return document.readyState"), "complete"));
            logger.info("Page loaded successfully");
        } catch (Exception e) {
            logger.error("Page did not load within {} seconds. Exception: {}", timeOutInSec, e.getMessage());
        }
    }

    //    Method to get the description of an element using By locator
    public String getElementDescription(By locator) {
//        check for NULL driver or locator to avoid NULLPoint Exception
        if (driver == null) {
            return "driver is null";
        }
        if (locator == null) {
            return "locator is null";
        }

//        find the element using the locator
        WebElement element = driver.findElement(locator);
//        get element attributes
        String name = element.getDomAttribute("name");
        String id = element.getDomAttribute("id");
        String text = element.getText();
        String className = element.getDomAttribute("class");
        String placeHolder = element.getDomAttribute("placeholder");

        try {
//        Return the description based on available attributes
            if (isNotEmpty(name)) {
                return "Element with name: " + name;
            } else if (isNotEmpty(id)) {
                return "Element with id: " + id;
            } else if (isNotEmpty(text)) {
                return "Element with text: " + truncate(text, 50);
            } else if (isNotEmpty(className)) {
                return "Element with class: " + className;
            } else if (isNotEmpty(placeHolder)) {
                return "Element with placeholder: " + placeHolder;
            }
        } catch (Exception e) {
            logger.error("Unable to describe the element: {}", e.getMessage());
        }
        return "Unable to describe the element";
    }

    //    utility method to check if String is not null or empty
    private boolean isNotEmpty(String value) {
        return value != null && !value.isEmpty();
    }

    //    Utility method to truncate long String
    private String truncate(String value, int maxLength) {
        if (value == null || value.length() <= maxLength) {
            return value;
        }
        return value.substring(0, maxLength) + "...";
    }
}
