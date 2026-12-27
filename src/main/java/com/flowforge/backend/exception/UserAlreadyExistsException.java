package com.flowforge.backend.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String email) {
        super("User Already Exists with email: " + email);
    }
}
