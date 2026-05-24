
package baseTest;

import io.restassured.RestAssured;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverFactory;

public class BaseTestApi {

    protected WebDriver driver; // sau public

    public WebDriver getDriver() {
        return driver;
    }
    @BeforeMethod
    public static void setup() {
        RestAssured.baseURI = "https://parabank.parasoft.com/parabank/services/bank";
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}

