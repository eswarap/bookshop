package com.wovenshop.catalogsvc.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.wovenshop.catalogsvc.domain.Book;
import com.wovenshop.catalogsvc.domain.BookService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping 
    public Iterable<Book> get() {
        return bookService.getAllBooks();
    }

    @GetMapping("{isbn}")
    public Book getBookDetails(@PathVariable String isbn) {
        return bookService.viewBookDetails(isbn);
    }

    @PostMapping
    @ResponseStatus(code = org.springframework.http.HttpStatus.CREATED) 
    public Book addBook(@Valid @RequestBody Book book) {
        return bookService.addBook(book);
    }

    @DeleteMapping ("{isbn}")
    @ResponseStatus(code = org.springframework.http.HttpStatus.NO_CONTENT)
    public void removeBook(@PathVariable String isbn) {
        bookService.removeBook(isbn);
    }

    @PostMapping("{isbn}/update")
    @ResponseStatus(code = org.springframework.http.HttpStatus.OK)
    public Book updateBook(@PathVariable String isbn,@Valid @RequestBody Book updatedBook) {
        return bookService.updateBook(isbn, updatedBook);
    }

    
}
