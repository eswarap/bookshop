package com.wovenshop.catalogsvc.domain;

import java.util.Optional;

public interface BookRepository {
    Iterable<Book> findAll();
    Optional<Book> findById(String isbn);
    boolean existsById(String isbn);
    Book save(Book book);
    void deleteById(String isbn);
}
