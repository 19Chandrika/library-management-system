package com.chandrika.library.exception;

public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(String bookId) {
        super("Book is currently issued: " + bookId);
    }
}
