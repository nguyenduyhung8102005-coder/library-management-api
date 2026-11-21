package com.hung.thuvien.dto.response;

import com.hung.thuvien.model.Book;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private Integer pages;
    private LocalDateTime createdAt;

    public static BookResponse from(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setPages(book.getPages());
        response.setCreatedAt(book.getCreatedAt());
        return response;
    }
}
