package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidLoginTest extends BaseTest {
    @Test
    public void testValidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername("valid_user@example.com");
            loginPage.enterPassword("ValidPassword123");
            loginPage.checkRememberMe();
            loginPage.clickLogin();

            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("salesforce.com"),
                    "Login was not successful or did not redirect correctly.");
        } catch (Exception e) {
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }
}
