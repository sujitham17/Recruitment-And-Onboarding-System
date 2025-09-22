package com.kce.recruitment.exception;

public class NotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L; // Add this line

    public NotFoundException(String message) {
        super(message);
    }
}
