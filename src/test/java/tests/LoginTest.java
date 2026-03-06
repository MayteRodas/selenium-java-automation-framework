package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.TestData;


public class LoginTest extends BaseTest {

    @Test
    public void successfulLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();
        //loginPage.enterUsername("tomsmith");
        //loginPage.enterPassword("SuperSecretPassword!");
        //loginPage.clickLogin();

        //loginPage.loginAs("tomsmith", "SuperSecretPassword!");

        loginPage.loginAs(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);
        String message = loginPage.getSuccessMessage();

        Assert.assertTrue(message.contains("You logged into a secure area!"));
    }


    @Test
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();
        loginPage.loginAs("wrongUser", "wrongPassword");

        String message = loginPage.getSuccessMessage();

        Assert.assertTrue(message.contains("Your username is invalid!"));
    }

}
