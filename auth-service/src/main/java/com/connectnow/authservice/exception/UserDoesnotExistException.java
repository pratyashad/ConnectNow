package com.connectnow.authservice.exception;

public class UserDoesnotExistException extends RuntimeException {
    public UserDoesnotExistException(String message) {
        super(message);
    }
}
