package com.hung.thuvien.service;

import com.hung.thuvien.dto.request.BookRequest;
import com.hung.thuvien.dto.response.BookResponse;

import java.util.List;

public interface BookService {
    List<BookResponse> getAll(String author);
    BookResponse getById(Long id);
    BookResponse save(BookRequest req);
    BookResponse update(Long id, BookRequest req);
    void delete(Long id);
}
