package com.wovenshop.catalogsvc.domain;

import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Iterable<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book viewBookDetails(String isbn) {
        return bookRepository.findById(isbn).orElseThrow(() -> {
            throw new BookNotFoundException(isbn);
        });
    }

    public Book addBook(Book book) {
        if (bookRepository.existsById(book.isbn())) {
            throw new BookAlreadyExistsException( book.isbn());
        }
        return bookRepository.save(book);
    }

    public void removeBook(String isbn) {
        if (!bookRepository.existsById(isbn)) {
            throw new BookNotFoundException(isbn);
        }
        bookRepository.deleteById(isbn);
    }

    public Book updateBook(String isbn, Book updatedBook) {

        if (!bookRepository.existsById(isbn)) {
            throw new BookNotFoundException("Book not found with ISBN: " + isbn);
        }
        return bookRepository.save(updatedBook);

    }
}
