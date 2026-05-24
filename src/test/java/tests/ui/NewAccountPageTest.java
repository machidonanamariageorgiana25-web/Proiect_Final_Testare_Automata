package tests.ui;

import baseTest.BaseTestUI;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NewAccountPage;

public class NewAccountPageTest extends BaseTestUI {
    @Test
    public void addBankAccountToUser () {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        NewAccountPage newAccountPage = new NewAccountPage(driver);
        newAccountPage.navigheazaLaOpenNewAccount();
        newAccountPage.selectAccountType("SAVINGS");
        newAccountPage.selectFromAccount();
        newAccountPage.clickOpenAccount();
        Assert.assertTrue(newAccountPage.getSuccessHeader(), "Bank account opened successfully.");
    }
}







