package com.hung.thuvien.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Book {
    private Long id;
    private String title;
    private String author;
    private Integer pages;
    private LocalDateTime createdAt;
}
