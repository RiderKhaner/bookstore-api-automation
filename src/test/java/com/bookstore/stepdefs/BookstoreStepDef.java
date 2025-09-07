package com.bookstore.stepdefs;

import com.bookstore.api.ApiClient;
import com.bookstore.data.factory.EndpointBuilder;
import com.bookstore.utils.JsonRequestBody;
import io.cucumber.java.en.When;

import net.minidev.json.JSONObject;
import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

@Timeout(5)
public class BookstoreStepDef {

    @Value("${base.url}")
    private String baseUrl;

    @Autowired
    ApiClient apiClient;

    @Autowired
    EndpointBuilder endpointBuilder;

    @When("I get all books")
    public void iGetAllBooks() {
        apiClient.sendGetRequest(this.baseUrl, endpointBuilder.booksEndpoint());
    }

    @When("I add new book with body {string} from file {string}")
    public void iAddNewBook(String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPostRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.booksEndpoint());
    }

    @When("I get book with id {int}")
    public void iGetBookWithId(int id) {
        apiClient.sendGetRequest(this.baseUrl, endpointBuilder.booksEndpoint(id));
    }

    @When("I update book with id {int} with body {string} from file {string}")
    public void iUpdateBookWithIdWithBodyFromFile(int id, String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPutRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.booksEndpoint(id));
    }

    @When("I delete the book with id {int}")
    public void iDeleteBookWithId(int id) {
        apiClient.sendDeleteRequest(this.baseUrl, endpointBuilder.booksEndpoint(id));
    }

    @When("I create book with invalid value with body {string} from file {string}")
    public void iCreateBookWithInvalidValueWithBodyFromFile(String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPostRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.booksEndpoint());
    }

    @When("I update book with id {int} with invalid value with body {string} from file {string}")
    public void iUpdateBookWithIdWithInvalidValueWithBodyFromFile(int id, String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPutRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.booksEndpoint(id));
    }

    @When("I Get all authors")
    public void iGetAllAuthors() {
        apiClient.sendGetRequest(this.baseUrl, endpointBuilder.authorsEndpoint());
    }

    @When("I add new author with body {string} from file {string}")
    public void iAddNewAuthorWithBodyFromFile(String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPostRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.authorsEndpoint());
    }

    @When("I get author with id {int}")
    public void iGetAuthorWithId(int id) {
        apiClient.sendGetRequest(this.baseUrl, endpointBuilder.authorsEndpoint(id));
    }

    @When("I update author with id {int} with body {string} from file {string}")
    public void iUpdateAuthorWithIdWithBodyFromFile(int id, String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPutRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.authorsEndpoint(id));
    }

    @When("I delete author with id {int}")
    public void iDeleteAuthorWithId(int id) {
        apiClient.sendDeleteRequest(this.baseUrl, endpointBuilder.authorsEndpoint(id));
    }

    @When("I create author with invalid value with body {string} from file {string}")
    public void iCreateAuthorWithInvalidValueWithBodyFromFile(String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPostRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.authorsEndpoint());
    }

    @When("I get authors by book id {int}")
    public void iGetAuthorsByBookId(int id) {
        apiClient.sendGetRequest(this.baseUrl, endpointBuilder.authorsByBookIdEndpoint(id));
    }

    @When("I update author with id {int} with invalid value with body {string} from file {string}")
    public void iUpdateAuthorWithIdWithInvalidValueWithBodyFromFile(int id, String bodyKey, String jsonFileName) {
        JSONObject bodyRequest = JsonRequestBody.getJsonFromFile(jsonFileName, bodyKey);
        apiClient.sendPutRequest(this.baseUrl, bodyRequest.toJSONString(), endpointBuilder.authorsEndpoint(id));
    }
}

