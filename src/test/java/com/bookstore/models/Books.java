package com.bookstore.models;

import lombok.Data;

@Data
public class Books {
    private Integer id;
    private String title;
    private String description;
    private String pageCount;
    private String excerpt;
    private String publishDate;
}