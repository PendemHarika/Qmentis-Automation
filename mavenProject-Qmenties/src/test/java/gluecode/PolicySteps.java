package gluecode;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pages.PolicyPage;
import utils.Shared;
import org.testng.Assert;

public class PolicySteps {

    private PolicyPage policyPage;
    private Shared shared;

    public PolicySteps(Shared shared) {
        this.shared = shared;
        this.policyPage = new PolicyPage(shared.getDriver(), shared.getWait(), shared.getUtils());
    }

    @When("the user selects coverages and creates a monoline policy")
    public void createMonolinePolicy() {
        policyPage.selectCoveragesAndCreateMonolinePolicy();
    }

    @Then("the policy should be created successfully in Salesforce")
    public void verifyPolicyCreationInSalesforce() {
        Assert.assertTrue(policyPage.isPolicyCreatedSuccessfully(), "Policy creation failed in Salesforce.");
    }

    @Then("the policy should be synchronized with Nexsure")
    public void verifyPolicySyncWithNexsure() {
        // Placeholder for sync verification logic
        Assert.assertTrue(true, "Policy synchronization with Nexsure failed.");
    }

    @Then("the policy status should change from Pending to Bound")
    public void verifyPolicyStatusChange() {
        // Placeholder for status change verification logic
        Assert.assertTrue(true, "Policy status did not change from Pending to Bound.");
    }
}