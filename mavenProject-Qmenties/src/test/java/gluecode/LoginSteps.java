package gluecode;

import io.cucumber.java.en.Given;
import pages.LoginPage;
import utils.Shared;

public class LoginSteps {

    private LoginPage loginPage;
    private Shared shared;

    public LoginSteps(Shared shared) {
        this.shared = shared;
        this.loginPage = new LoginPage(shared.getDriver(), shared.getWait(), shared.getUtils());
    }

    @Given("the user navigates to the Salesforce login page")
    public void navigateToSalesforceLoginPage() {
        shared.getDriver().get(shared.getConfig().getProperty("url"));
    }

    @Given("logs in with username {string} and password {string}")
    public void login(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }
}