package gluecode;

import io.cucumber.java.en.When;
import pages.ClientAccountPage;
import utils.Shared;

public class ClientAccountSteps {

    private ClientAccountPage clientAccountPage;
    private Shared shared;

    public ClientAccountSteps(Shared shared) {
        this.shared = shared;
        this.clientAccountPage = new ClientAccountPage(shared.getDriver(), shared.getWait(), shared.getUtils());
    }

    @When("the user selects an existing client account")
    public void selectExistingClientAccount() {
        clientAccountPage.selectExistingClientAccount();
    }
}