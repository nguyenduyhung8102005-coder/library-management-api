package com.hung.thuvien.service.impl;

import com.hung.thuvien.exception.BookNotFoundException;
import com.hung.thuvien.dto.request.BookRequest;
import com.hung.thuvien.dto.response.BookResponse;
import com.hung.thuvien.exception.DuplicateBookException;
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
        return BookResponse.from(book);
    }

    @Override
    public BookResponse save(BookRequest req) {
        if(isDuplicate(req.getTitle(), req.getAuthor(), null)){
            throw new DuplicateBookException(req.getTitle(), req.getAuthor());
        }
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
        if(isDuplicate(req.getTitle(), req.getAuthor(), id)){
            throw new DuplicateBookException(req.getTitle(), req.getAuthor());
        }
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

    //hàm chuẩn hoá
    private String normalize(String s) {
        return s == null ? "" : s.trim().toLowerCase();
    }
    private boolean isDuplicate(String title, String author, Long excludeId) {
        String t = normalize(title);
        String a = normalize(author);
        return bookRepository.findAll().stream()
                .filter(b -> excludeId == null || !b.getId().equals(excludeId))   // bỏ qua chính nó
                .anyMatch(b -> normalize(b.getTitle()).equals(t)
                        && normalize(b.getAuthor()).equals(a));               // gặp 1 cuốn trùng là dừng, trả true
    }

}
