package tests.ui;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginPageTest extends BaseTest {

    @Test
    public void LoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");
        Assert.assertTrue(loginPage.isAccountsOverviewDisplayed(), "Accounts Overview");
    }

}







