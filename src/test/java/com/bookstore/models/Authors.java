package com.bookstore.models;

import lombok.Data;

@Data
public class Authors {
    private Integer id;
    private Integer idBook;
    private String firstName;
    private String lastName;
}