package com.example.demo.bdd;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class SampleApiStepDefs {
    private Response response;
    private String baseUri = "http://localhost:8080";
    private final java.util.Map<String, String> vars = new java.util.HashMap<>();
    private final ObjectMapper mapper = new ObjectMapper();

    @Given("the API is running")
    public void the_api_is_running() {
        // Optionally check health or just assume running
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String endpoint) {
        endpoint = resolvePlaceholders(endpoint);
        response = RestAssured.given().baseUri(baseUri).when().get(endpoint);
    }

    @When("I send a POST request to {string} with body:")
    public void i_send_a_post_request_to_with_body(String endpoint, String body) {
    endpoint = resolvePlaceholders(endpoint);
    response = RestAssured.given()
        .baseUri(baseUri)
        .contentType(ContentType.JSON)
        .body(body)
        .when()
        .post(endpoint);
        System.out.println("[DEBUG] POST " + endpoint + " -> " + response.getStatusCode() + " : " + response.getBody().asString());
    }

    @When("I send a PUT request to {string} with body:")
    public void i_send_a_put_request_to_with_body(String endpoint, String body) {
    endpoint = resolvePlaceholders(endpoint);
    response = RestAssured.given()
        .baseUri(baseUri)
        .contentType(ContentType.JSON)
        .body(body)
        .when()
        .put(endpoint);
    System.out.println("[DEBUG] PUT " + endpoint + " -> " + response.getStatusCode() + " : " + response.getBody().asString());
    }

    @Then("the response status should be {int}")
    public void the_response_status_should_be(Integer status) {
        assertThat(response.getStatusCode(), is(status));
    }

    @Then("the response body should be {string}")
    public void the_response_body_should_be(String expected) {
        assertThat(response.getBody().asString(), is(expected));
    }

    @Then("the response JSON should have {string} with value {string}")
    public void the_response_json_should_have_with_value(String key, String value) {
        String actual = response.jsonPath().getString(key);
        System.out.println("[DEBUG] checking JSON key '" + key + "' -> '" + actual + "'");
        assertThat(actual, is(value));
    }

    @Then("I save the response JSON {string} as {string}")
    public void i_save_the_response_json_as(String jsonKey, String varName) {
        String value = response.jsonPath().getString(jsonKey);
        System.out.println("[DEBUG] saving JSON key '" + jsonKey + "' as '" + varName + "' -> '" + value + "'");
        vars.put(varName, value);
    }

    private String resolvePlaceholders(String endpoint) {
        // replace {var} patterns
        for (java.util.Map.Entry<String, String> entry : vars.entrySet()) {
            endpoint = endpoint.replace("{" + entry.getKey() + "}", entry.getValue());
        }
        return endpoint;
    }

    @Then("the response JSON should not have {string}")
    public void the_response_json_should_not_have(String key) {
        // jsonPath returns null for missing keys
        String actual = response.jsonPath().getString(key);
        System.out.println("[DEBUG] checking JSON key absence '" + key + "' -> '" + actual + "'");
        assertThat(actual, is(nullValue()));
    }

    // response status step is defined earlier in the file
}
