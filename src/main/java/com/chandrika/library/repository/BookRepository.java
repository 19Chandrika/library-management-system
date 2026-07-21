package com.chandrika.library.repository;

import com.chandrika.library.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    void save(Book book);
    Optional<Book> findById(String bookId);
    List<Book> findAll();
}
