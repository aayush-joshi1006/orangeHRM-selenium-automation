package com.orangehrm.pages;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private final ActionDriver actionDriver;

    //    define locators using By class
    private final By adminTab = By.xpath("//span[text()='Admin']");
    private final By userIdButton = By.className("oxd-userdropdown-name");
    private final By logoutButton = By.xpath("//a[text()='Logout']");
    private final By orangeHRLogo = By.xpath("//div[@class='oxd-brand-banner']//img");

    //    Initialize the ActionDriver object  by passing WebDriver instance
//    public HomePage(WebDriver driver) {
//        this.actionDriver = new ActionDriver(driver);
//    }

    //    Initialize the ActionDriver object by passing WebDriver instance
    public HomePage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    //    Method to verify if admin tab is visible
    public boolean isAdminTabVisible() {
        return actionDriver.isDisplayed(adminTab);
    }

    //    Method to verify if OrangeHRM logo is visible
    public boolean isOrangeHRMLogoVisible() {
        return actionDriver.isDisplayed(orangeHRLogo);
    }

    //    Method to perform logout operation
    public void logout() {
        actionDriver.click(userIdButton);
        actionDriver.click(logoutButton);
    }

}
