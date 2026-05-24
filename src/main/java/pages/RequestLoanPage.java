package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RequestLoanPage extends BasePage {

    @FindBy(xpath = "//a[@href='requestloan.htm']")
    WebElement openRequestLoanLink;
    @FindBy(id = "amount")
    WebElement loanAmount;
    @FindBy(id = "downPayment")
    WebElement downPayment;
    @FindBy(id = "fromAccountId")
    WebElement selectFromAccount;
    @FindBy(xpath = "//input[@value='Apply Now']")
    WebElement applyNow;
    @FindBy(id = "loanStatus")
    WebElement loanRequestProcessed;

    public RequestLoanPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void navigheazaLaRequestLoan() {
        waitUtils.waitForElementVisible(openRequestLoanLink).click();
    }

    public void setLoanAmount(String suma) {
        waitUtils.waitForElementVisible(loanAmount);
        loanAmount.sendKeys(suma);
    }

    public void setDownPayment(String sumaAvans) {
        waitUtils.waitForElementVisible(downPayment);
        downPayment.sendKeys(sumaAvans);
    }

    public void setSelectFromAccount() {
        waitUtils.waitForElementVisible(selectFromAccount);
        Select select = new Select(selectFromAccount);
        select.selectByIndex(1);
    }

    public void setApplyNow() {
        waitUtils.waitForElementVisible(applyNow).click();

    }

    public void setLoanRequestProcessed() {
        waitUtils.waitForElementVisible(loanRequestProcessed).isDisplayed();
    }

    public boolean loanIsApproved() {
        waitUtils.waitForElementVisible(loanRequestProcessed);
        String statusReal = loanRequestProcessed.getText();
        return statusReal.equalsIgnoreCase("Approved");
    }
    public boolean loanIsNotApproved(){
        waitUtils.waitForElementVisible(loanRequestProcessed);
        String statusReal = loanRequestProcessed.getText();
        return statusReal.equalsIgnoreCase("Denied");
    }
}