package tests.ui;

import baseTest.BaseTestUi;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.RequestLoanPage;

public class RequestLoanPageTest extends BaseTestUi {

    @Test
    public void requestLoan() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        RequestLoanPage requestLoanPage = new RequestLoanPage(driver);
        requestLoanPage.navigheazaLaRequestLoan();
        requestLoanPage.setLoanAmount("100");
        requestLoanPage.setDownPayment("10");
        requestLoanPage.setSelectFromAccount();
        requestLoanPage.setApplyNow();

        Assert.assertTrue(requestLoanPage.loanIsApproved(), "Cererea de împrumut nu a fost aprobată!");
    }
    @Test
    public void requestLoan2() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");
        RequestLoanPage requestLoanPage = new RequestLoanPage(driver);
        requestLoanPage.navigheazaLaRequestLoan();
        requestLoanPage.setLoanAmount("10000");
        requestLoanPage.setDownPayment("5000");
        requestLoanPage.setSelectFromAccount();
        requestLoanPage.setApplyNow();

        Assert.assertTrue(requestLoanPage.loanIsNotApproved(), "Cererea de împrumut  a fost aprobată!");
    }
}
