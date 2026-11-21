package com.hung.thuvien.repository;

import com.hung.thuvien.dto.request.BookRequest;
import com.hung.thuvien.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    List<Book> findAll();
    Optional<Book> finById(Long id);
    Book save(Book req);
    Boolean existById(Long id);
    void deleteById(Long id);
}
