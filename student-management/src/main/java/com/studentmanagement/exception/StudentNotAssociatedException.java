package com.studentmanagement.exception;

public class StudentNotAssociatedException extends RuntimeException {
    public StudentNotAssociatedException(String message) {
        super(message);
    }
}
