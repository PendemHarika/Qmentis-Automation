package gluecode;

import io.cucumber.java.en.When;
import pages.OpportunityPage;
import utils.Shared;

public class OpportunitySteps {

    private OpportunityPage opportunityPage;
    private Shared shared;

    public OpportunitySteps(Shared shared) {
        this.shared = shared;
        this.opportunityPage = new OpportunityPage(shared.getDriver(), shared.getWait(), shared.getUtils());
    }

    @When("the user creates a new opportunity with mandatory details")
    public void createNewOpportunity() {
        opportunityPage.createNewOpportunityWithMandatoryDetails();
    }
}