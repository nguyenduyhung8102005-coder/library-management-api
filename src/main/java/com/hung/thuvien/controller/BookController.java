package com.hung.thuvien.controller;


import com.hung.thuvien.dto.request.BookRequest;
import com.hung.thuvien.dto.response.BookResponse;
import com.hung.thuvien.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
    public final BookService bookService;

    @GetMapping("/")
    public List<BookResponse> getAll(@RequestParam(required = false) String author) {
        return bookService.getAll(author);
    }

    @GetMapping("/{id}")
    public BookResponse getBookById(@PathVariable long id){
        return bookService.getById(id);
    }

    @PostMapping("/create")
    public BookResponse createBook(@RequestBody BookRequest book){
        BookResponse bookResponse = bookService.save(book);
        return bookResponse;
    }

    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id, @RequestBody BookRequest request) {
        return bookService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
