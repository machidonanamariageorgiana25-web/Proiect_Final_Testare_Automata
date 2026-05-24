package tests.ui;

import baseTest.BaseTestUI;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;

//Register Test
public class RegisterPageTest extends BaseTestUI {

    @Test(priority = 1)
    public void registerWithNewUser() {
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
        String username = "A198";
        String password = "Cxm12";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerUser(username, password);

        Assert.assertTrue(registerPage.esteContulCreat(), "Contul nu a putut fi creat cu succes!");
    }

    @Test(priority = 2)
    public void registerWithExistingUser(){
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
        String username2 = "A198";
        String password2 = "Cxm12";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerUser(username2, password2);

        Assert.assertTrue(registerPage.userulExistaDeja(), "This username not exists.");
    }
}