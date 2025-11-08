package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import framework.base.DriverFactory;
import org.testng.Assert;

public class AlertsSteps {
    @Given("user is on demoqa alerts page")
    public void open_alerts() {
        DriverFactory.getDriver().get("https://demoqa.com/alerts");
    }

    @When("user clicks the alert button")
    public void click_alert() {
        DriverFactory.getDriver().findElement(org.openqa.selenium.By.id("alertButton")).click();
    }

    @Then("the alert text should be displayed and accepted")
    public void handle_alert() {
        Alert a = DriverFactory.getDriver().switchTo().alert();
        Assert.assertNotNull(a.getText());
        a.accept();
    }
}
