package com.hung.thuvien.controller;


import com.hung.thuvien.dto.request.BookRequest;
import com.hung.thuvien.dto.response.BookResponse;
import com.hung.thuvien.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping("/")
    public List<BookResponse> getAll(@RequestParam(required = false) String author) {
        return bookService.getAll(author);
    }

    @GetMapping("/{id}")
    public BookResponse getBookById(@PathVariable long id){
        return bookService.getById(id);
    }

    @PostMapping("/create")
    public BookResponse createBook(@Valid @RequestBody BookRequest book){
        BookResponse bookResponse = bookService.save(book);
        return bookResponse;
    }

    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        return bookService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
