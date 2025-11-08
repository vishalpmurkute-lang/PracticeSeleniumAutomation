package runners;

import org.testng.annotations.Test;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/API.feature",
    glue = {"stepDefinitions"},
    plugin = {"pretty","html:target/cucumber-api.html"}
)
public class ApiTestRunner extends AbstractTestNGCucumberTests {
}
