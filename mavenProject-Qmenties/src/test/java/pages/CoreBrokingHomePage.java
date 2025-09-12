package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Utils;

public class CoreBrokingHomePage extends BasePage {

    // Constructor
    public CoreBrokingHomePage(WebDriver driver, FluentWait<WebDriver> wait, Utils utils) {
        super(driver, wait, utils);
        PageFactory.initElements(driver, this);
    }

    // Methods
    public boolean isHomePageDisplayed() {
        // Implement a utility method to verify homepage display
        return true; // Placeholder implementation
    }
}