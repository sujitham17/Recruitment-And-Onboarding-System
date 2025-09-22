package com.kce.recruitment.exception;

public class ValidationException extends RuntimeException {
    private static final long serialVersionUID = 1L; // Add this line

    public ValidationException(String message) {
        super(message);
    }
}
