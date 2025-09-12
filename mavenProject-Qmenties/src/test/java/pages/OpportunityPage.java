package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Utils;

public class OpportunityPage extends BasePage {

    // Constructor
    public OpportunityPage(WebDriver driver, FluentWait<WebDriver> wait, Utils utils) {
        super(driver, wait, utils);
        PageFactory.initElements(driver, this);
    }

    // Methods
    public void createNewOpportunityWithMandatoryDetails() {
        // Placeholder for creating a new opportunity
        // Implement using utils method for interaction
    }
}