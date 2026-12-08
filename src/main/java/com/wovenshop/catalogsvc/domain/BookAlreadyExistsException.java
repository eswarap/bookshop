package com.wovenshop.catalogsvc.domain;

/**
 * BookAlreadyExistsException
 */
public class BookAlreadyExistsException extends RuntimeException {

    public BookAlreadyExistsException(String isbn) {
        super("Book already exists with ISBN: " + isbn );
    }

}
