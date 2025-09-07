package com.bookstore.stepdefs;

import com.bookstore.api.ApiClient;
import com.bookstore.models.Authors;
import com.bookstore.models.Books;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;

@Timeout(5)
public class VerificationStepDef {

    @Autowired
    ApiClient apiClient;

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int statusCode) {
        Assertions.assertEquals(statusCode, apiClient.getResponse().getStatusCode());
    }

    @And("the response should contain a list of books")
    public void theResponseShouldContainAListOfBooks() {
        apiClient.getResponse().as(Books[].class);
    }

    @And("the book title should be {string}")
    public void theBookTitleShouldBe(String expectedtitle) {
        String actualTitle = apiClient.getResponse().as(Books.class).getTitle();
        Assertions.assertEquals(expectedtitle, actualTitle);
    }

    @And("the response should contain a list of authors")
    public void theResponseShouldContainAListOfAuthors() {
        apiClient.getResponse().as(Authors[].class);
    }

    @And("the author first name should be {string}")
    public void theAuthorFirstNameShouldBe(String expectedFirstName) {
        String actualFirstName = apiClient.getResponse().as(Authors.class).getFirstName();
        Assertions.assertEquals(expectedFirstName, actualFirstName);
    }
}
