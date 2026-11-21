package com.hung.thuvien.service.impl;

import com.hung.thuvien.Exception.BookNotFoundException;
import com.hung.thuvien.dto.request.BookRequest;
import com.hung.thuvien.dto.response.BookResponse;
import com.hung.thuvien.model.Book;
import com.hung.thuvien.repository.BookRepository;
import com.hung.thuvien.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    @Override
    public List<BookResponse> getAll(String author) {
        return bookRepository.findAll().stream()
                .filter(b -> author == null
                        || (b.getAuthor() != null && b.getAuthor().toLowerCase().contains(author.toLowerCase())))
                .map(BookResponse::from)              // Model sang DTO
                .toList();
    }

    @Override
    public BookResponse getById(Long id) {
        Book book = findById(id);
        BookResponse bookResponse = new BookResponse();
        bookResponse.setId(book.getId());
        bookResponse.setTitle(book.getTitle());
        bookResponse.setAuthor(book.getAuthor());
        bookResponse.setPages(book.getPages());
        bookResponse.setCreatedAt(book.getCreatedAt());
        return bookResponse;
    }

    @Override
    public BookResponse save(BookRequest req) {
        Book book = new Book();
        book.setTitle(req.getTitle());
        book.setPages(req.getPages());
        book.setAuthor(req.getAuthor());
        book.setCreatedAt(LocalDateTime.now());
        return BookResponse.from(bookRepository.save(book));
    }

    @Override
    public BookResponse update(Long id,BookRequest req) {
        Book book = findById(id);
        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setPages(req.getPages());
        bookRepository.save(book);
        return BookResponse.from(book);
    }

    @Override
    public void delete(Long id) {
        if(!bookRepository.existById(id)){
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
    }
    private Book findById(Long id){
        return bookRepository.finById(id).orElseThrow(() -> new BookNotFoundException(id));
    }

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
