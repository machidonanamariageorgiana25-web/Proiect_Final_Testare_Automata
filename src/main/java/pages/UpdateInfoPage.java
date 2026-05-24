package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdateInfoPage extends BasePage {

    public UpdateInfoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[@href='updateprofile.htm']")
    WebElement selectUpdateContactInfo;
    @FindBy(id = "customer.firstName")
    WebElement firstName;
    @FindBy(xpath = "// input[@type='button']")
    WebElement updateProfileButton;
    @FindBy(xpath = "//h1[@class='title' and text()='Update Profile']")
    WebElement successTitle;

    public void actualizarePrenume(String prenumeNou) {
        selectUpdateContactInfo.click();
        waitUtils.waitForElementVisible(firstName).clear();
        firstName.sendKeys(prenumeNou);
        updateProfileButton.click();
        successTitle.click();
    }

    public boolean esteProfilulActualizat() {
        return waitUtils.waitForElementVisible(successTitle).isDisplayed();
    }
}

