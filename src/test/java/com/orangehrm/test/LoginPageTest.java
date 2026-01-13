package com.orangehrm.test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseClass {
    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupPages() {
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
    }

    @Test
    public void verifyValidLoginTest() {
        loginPage.login("Admin", "admin123");
        Assert.assertTrue(homePage.isAdminTabVisible(), "Admin Tab should be visible after successfully login");
        homePage.logout();
        staticWait(2);
    }

    @Test
    public void verifyInvalidLoginTest() {
        loginPage.login("admin", "admin");
        String expectedText = "Invalid credentials";
        Assert.assertTrue(loginPage.verifyErrorMessage(expectedText), "Test Failed: Invalid Error Message");
    }
}
