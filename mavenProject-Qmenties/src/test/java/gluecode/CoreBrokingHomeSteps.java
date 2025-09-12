package gluecode;

import io.cucumber.java.en.Given;
import pages.CoreBrokingHomePage;
import utils.Shared;

public class CoreBrokingHomeSteps {

    private CoreBrokingHomePage coreBrokingHomePage;
    private Shared shared;

    public CoreBrokingHomeSteps(Shared shared) {
        this.shared = shared;
        this.coreBrokingHomePage = new CoreBrokingHomePage(shared.getDriver(), shared.getWait(), shared.getUtils());
    }

    @Given("the user is on the Core Broking homepage")
    public void verifyHomePage() {
        assert coreBrokingHomePage.isHomePageDisplayed();
    }
}