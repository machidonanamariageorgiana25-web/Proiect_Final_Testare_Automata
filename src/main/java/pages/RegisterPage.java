package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends BasePage {
    //Constructor
    public RegisterPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Locatori
    @FindBy(linkText = "Register")
    WebElement registerLink;

    @FindBy(id = "customer.firstName")
    WebElement firstName;

    @FindBy(id = "customer.lastName")
    WebElement lastName;

    @FindBy(id = "customer.address.street")
    WebElement address;

    @FindBy(id = "customer.address.city")
    WebElement city;

    @FindBy(id = "customer.address.state")
    WebElement state;

    @FindBy(id = "customer.address.zipCode")
    WebElement zipCode;

    @FindBy(id = "customer.phoneNumber")
    WebElement phoneNumber;

    @FindBy(id = "customer.ssn")
    WebElement ssn;

    @FindBy(id = "customer.username")
    WebElement username;

    @FindBy(id = "customer.password")
    WebElement password;

    @FindBy(id = "repeatedPassword")
    WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Register']")
    WebElement registerButton;

    @FindBy(xpath = "//h1[@class='title']")
    WebElement welcomeTitle;

    @FindBy(xpath = "//span[@id='customer.username.errors']")
    WebElement usernameExist;


    public void registerUser(String user, String pass) {
        waitUtils.waitForElementVisible(firstName);
        firstName.sendKeys("User2");
        lastName.sendKeys("2");
        address.sendKeys("Brasov");
        city.sendKeys("Brasov");
        state.sendKeys("Romania");
        zipCode.sendKeys("500122");
        phoneNumber.sendKeys("0729878930");
        ssn.sendKeys("520");
        username.sendKeys(user);
        password.sendKeys(pass);
        confirmPassword.sendKeys(pass);
        registerButton.click();

    }


    public boolean esteContulCreat() {
        try {
            return waitUtils.waitForElementVisible(welcomeTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }

    }

    public boolean userulExistaDeja() {
        try {
            return waitUtils.waitForElementVisible(usernameExist).isDisplayed();
        } catch (Exception e) {
            return false;
        }

    }

}




