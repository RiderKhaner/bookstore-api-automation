package com.bookstore.data.factory;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EndpointFactory {

    AUTHORS_ENDPOINT("/api/v1/Authors/"),
    AUTHORS_BY_BOOK_ID_ENDPOINT("/api/v1/Authors/authors/books/"),
    BOOKS_ENDPOINT("/api/v1/Books/");

    private String endpoint;
}
