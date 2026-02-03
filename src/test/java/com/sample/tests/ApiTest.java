package com.sample.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class ApiTest {
    @Test
    public void apiTest() {
        RestAssured.given()
                .baseUri("https://jsonplaceholder.typicode.com/")
                .basePath("/posts")
                .contentType(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(200)
                .log().body();
    }
}
