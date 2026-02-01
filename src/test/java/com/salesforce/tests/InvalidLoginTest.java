package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {
    @Test
    public void testInvalidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.performLogin("invalid_user@test.com", "WrongPassword!");

            String actualError = loginPage.getErrorMessage();
            String expectedError = "Please check your username and password. If you still can't log in, contact your Salesforce administrator.";

            Assert.assertEquals(actualError, expectedError, "Error message mismatch for invalid login.");
        } catch (Exception e) {
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    @Test
    public void testEmptyCredentials() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.clickLogin();

            String actualError = loginPage.getErrorMessage();
            Assert.assertFalse(actualError.isEmpty(), "Error message should be displayed for empty credentials.");
        } catch (Exception e) {
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }
}
