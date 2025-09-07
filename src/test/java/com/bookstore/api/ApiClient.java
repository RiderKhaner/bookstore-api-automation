package com.bookstore.api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import lombok.Getter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import static io.restassured.RestAssured.given;

@Getter
@Component
@Scope(value = "cucumber-glue")
public class ApiClient {

    public Response response;

    public void sendPostRequest(String baseUrl, Object body, String endpoint) {
        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .baseUri(baseUrl)
                .log().all()
                .when()
                .post(endpoint);
    }

    public void sendPutRequest(String baseUrl, Object body, String endpoint) {
        response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .baseUri(baseUrl)
                .log().all()
                .when()
                .put(endpoint);
    }

    public void sendGetRequest(String baseUrl, String endpoint) {
        response = given()
                .accept(ContentType.JSON)
                .baseUri(baseUrl)
                .log().all()
                .when()
                .get(endpoint);
    }

    public void sendDeleteRequest(String baseUrl, String endpoint) {
        response = given()
                .baseUri(baseUrl)
                .log().all()
                .when()
                .delete(endpoint);
    }
}
