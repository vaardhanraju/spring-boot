package com.studentmanagement.exception;

public class BookAlreadyAssignedException extends RuntimeException {
    public BookAlreadyAssignedException(String message) {
        super(message);
    }
}
