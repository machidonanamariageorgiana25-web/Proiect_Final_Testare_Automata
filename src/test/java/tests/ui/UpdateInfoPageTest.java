package tests.ui;

import baseTest.BaseTestUi;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.UpdateInfoPage;

    public class UpdateInfoPageTest extends BaseTestUi {

        @Test
        public void testUpdate() {
            driver.get("https://parabank.parasoft.com/parabank/index.htm");
            new LoginPage(driver).login("john", "demo");
            UpdateInfoPage updateInfoPage = new UpdateInfoPage(driver);
            updateInfoPage.actualizarePrenume("Ana");
            Assert.assertTrue(updateInfoPage.esteProfilulActualizat(),"Update fail");

        }

    }

