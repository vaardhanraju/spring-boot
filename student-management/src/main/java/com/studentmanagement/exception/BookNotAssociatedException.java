package com.studentmanagement.exception;

public class BookNotAssociatedException extends RuntimeException {
    public BookNotAssociatedException(String message) {
        super(message);
    }
}
