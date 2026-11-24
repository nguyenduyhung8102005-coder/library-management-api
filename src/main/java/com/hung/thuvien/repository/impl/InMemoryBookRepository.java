package com.hung.thuvien.repository.impl;


import com.hung.thuvien.model.Book;
import com.hung.thuvien.repository.BookRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBookRepository implements BookRepository {
    private final Map<Long, Book> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public InMemoryBookRepository() {
        save(createSampleBook("Clean Code", "Robert C. Martin", 464));
        save(createSampleBook("Effective Java", "Joshua Bloch", 412));
    }

    private Book createSampleBook(String title, String author, int pages) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPages(pages);
        book.setCreatedAt(LocalDateTime.now());
        return book;
    }
    @Override
    public List<Book> findAll() {
        return store.values().stream().toList();
    }

    @Override
    public Optional<Book> finById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Book save(Book req) {
        if(req.getId() == null){
            req.setId(idGenerator.incrementAndGet());
        }
        store.put(req.getId(), req);
        return req;
    }


    @Override
    public boolean existById(Long id) {
        return store.containsKey(id);
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
