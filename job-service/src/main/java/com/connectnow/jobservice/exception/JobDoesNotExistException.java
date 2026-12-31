package com.connectnow.jobservice.exception;

public class JobDoesNotExistException extends RuntimeException {
    public JobDoesNotExistException(String message) {
        super(message);
    }
}
