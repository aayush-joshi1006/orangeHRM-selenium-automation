package com.orangehrm.pages;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    //    Define locators using By
    private final By userNameField = By.name("username");
    private final By passwordField = By.cssSelector("input[type='password']");
    private final By loginButton = By.xpath(" //button[text()=' Login ']");
    private final By errorMessage = By.xpath("//p[text()='Invalid credentials']");
    private final ActionDriver actionDriver;

    //    Initialize the ActionDriver object  by passing WebDriver instance
  /*  public LoginPage(WebDriver driver) {
        this.actionDriver = new ActionDriver(driver);
    }  */

    //    Initialize the ActionDriver object by passing WebDriver instance
    public LoginPage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    //    method to perform login
    public void login(String username, String password) {
        actionDriver.enterText(userNameField, username);
        actionDriver.enterText(passwordField, password);
        actionDriver.click(loginButton);
    }

    //    method to check if error message is displayed
    public boolean isErrorMessageDisplayed() {
        return actionDriver.isDisplayed(errorMessage);
    }

    //    method to get text from the error message
    public String getErrorMessageText() {
        return actionDriver.getText(errorMessage);
    }

    //    verify if error is correct or not
    public boolean verifyErrorMessage(String expectedError) {
        return actionDriver.compareText(errorMessage, expectedError);
    }
}
