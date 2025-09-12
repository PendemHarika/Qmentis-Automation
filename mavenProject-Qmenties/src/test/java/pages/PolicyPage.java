package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Utils;

public class PolicyPage extends BasePage {

    // Constructor
    public PolicyPage(WebDriver driver, FluentWait<WebDriver> wait, Utils utils) {
        super(driver, wait, utils);
        PageFactory.initElements(driver, this);
    }

    // Methods
    public void selectCoveragesAndCreateMonolinePolicy() {
        // Placeholder for selecting coverages and creating a monoline policy
        // Implement using utils method for interaction
    }

    public boolean isPolicyCreatedSuccessfully() {
        // Placeholder for verifying policy creation
        // Implement using utils method for validation
        return true; // Placeholder implementation
    }
}