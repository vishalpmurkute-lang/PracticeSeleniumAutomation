package stepDefinitions;

import framework.pages.ElementsPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ElementsSteps {
    ElementsPage page;

    @Given("user is on the demoqa text box page")
    public void user_on_textbox() {
        page = new ElementsPage(new framework.base.DriverFactory().getDriver());
        page.openTextBox();
    }

    @When("user fills the form with {string} and {string} and {string}")
    public void fills_form(String name, String email, String addr) {
        page.fillForm(name, email, addr);
    }

    @Then("form should be submitted successfully")
    public void verify_submit() {
        Assert.assertTrue(page.isSubmitted());
    }
}
