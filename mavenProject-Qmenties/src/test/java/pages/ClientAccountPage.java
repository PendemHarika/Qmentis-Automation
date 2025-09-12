package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Utils;

public class ClientAccountPage extends BasePage {

    // Constructor
    public ClientAccountPage(WebDriver driver, FluentWait<WebDriver> wait, Utils utils) {
        super(driver, wait, utils);
        PageFactory.initElements(driver, this);
    }

    // Methods
    public void selectExistingClientAccount() {
        // Placeholder for selecting an existing client account
        // Implement using utils method for interaction
    }
}