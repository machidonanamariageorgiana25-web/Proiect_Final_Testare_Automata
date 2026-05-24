    package pages;

    import org.openqa.selenium.By;
    import org.openqa.selenium.Keys;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;
    import org.openqa.selenium.support.FindBy;
    import org.openqa.selenium.support.PageFactory;
    import org.openqa.selenium.support.ui.Select;

    public class NewAccountPage extends BasePage{

        @FindBy(linkText = "Open New Account")
        WebElement openAccountLink;

        @FindBy(id = "type")
        WebElement accountType;

        @FindBy(id = "fromAccountId")
        WebElement fromAccount;

        @FindBy(css = "input[value='Open New Account']")
        WebElement openAccountBtn;

        @FindBy(css = "#openAccountResult h1.title")
        WebElement successTitle;


        public NewAccountPage(WebDriver driver) {
            super(driver);
            PageFactory.initElements(driver, this);
        }
        public void navigheazaLaOpenNewAccount() {
           waitUtils.waitForElementVisible(openAccountLink).click();
        }
        public void selectAccountType(String type) {
            waitUtils.waitForElementVisible(accountType);
            new Select(accountType).selectByVisibleText(type);
        }

        public void selectFromAccount() {
                waitUtils.waitForClick(driver, By.id("fromAccountId"));
                fromAccount.click();
                fromAccount.sendKeys(Keys.ARROW_DOWN);
                fromAccount.sendKeys(Keys.ENTER);
        }

        public void clickOpenAccount() {
            waitUtils.waitForElementVisible(openAccountBtn).click();
        }

        public boolean getSuccessHeader(){
            return waitUtils.waitForElementVisible(successTitle).isDisplayed();
        }
    }

