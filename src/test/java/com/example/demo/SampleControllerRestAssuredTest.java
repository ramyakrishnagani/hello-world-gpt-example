package com.example.demo;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SampleControllerRestAssuredTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8080;
    }

    @Test
    public void testHelloEndpoint() {
        given()
        .when()
            .get("/api/hello")
        .then()
            .statusCode(200)
            .body(equalTo("Hello, World!"));
    }

    @Test
    public void testEchoEndpoint() {
        String json = "{\"message\":\"test\"}";
        given()
            .contentType(ContentType.JSON)
            .body(json)
        .when()
            .post("/api/echo")
        .then()
            .statusCode(200)
            .body("message", equalTo("test"));
    }
}
