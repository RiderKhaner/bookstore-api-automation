package com.bookstore.data.factory;

import org.springframework.stereotype.Component;

import static com.bookstore.data.factory.EndpointFactory.*;

@Component
public class EndpointBuilder {

    public String booksEndpoint() { return BOOKS_ENDPOINT.getEndpoint(); }

    public String booksEndpoint(Integer id) { return BOOKS_ENDPOINT.getEndpoint() + id; }

    public String authorsEndpoint() { return AUTHORS_ENDPOINT.getEndpoint(); }

    public String authorsEndpoint(Integer id) { return AUTHORS_ENDPOINT.getEndpoint() + id; }

    public String authorsByBookIdEndpoint(Integer id) { return AUTHORS_BY_BOOK_ID_ENDPOINT.getEndpoint() + id; }

}
