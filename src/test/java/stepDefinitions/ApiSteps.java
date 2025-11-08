package stepDefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import org.testng.Assert;

public class ApiSteps {
    Response resp;

    @Given("user creates a post with title {string} and body {string}")
    public void create_post(String title, String body) {
        resp = given()
                 .baseUri("https://jsonplaceholder.typicode.com")
                 .header("Content-Type","application/json")
                 .body("{\"title\":\""+title+"\",\"body\":\""+body+"\",\"userId\":1}")
               .when().post("/posts")
               .then().extract().response();
    }

    @Then("API returns status 201")
    public void check_status() {
        Assert.assertEquals(resp.getStatusCode(),201);
    }
}
