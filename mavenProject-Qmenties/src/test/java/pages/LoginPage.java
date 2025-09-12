package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Utils;

public class LoginPage extends BasePage {

    // Locators
    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "Login")
    private WebElement loginButton;

    // Constructor
    public LoginPage(WebDriver driver, FluentWait<WebDriver> wait, Utils utils) {
        super(driver, wait, utils);
        PageFactory.initElements(driver, this);
    }

    // Methods
    public void enterUsername(String username) {
        utils.inputText(usernameField, username);
    }

    public void enterPassword(String password) {
        utils.inputText(passwordField, password);
    }

    public void clickLoginButton() {
        utils.clickElement(loginButton);
    }
}