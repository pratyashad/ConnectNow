package com.connectnow.jobservice.exception;

public class JobAlreadyExistException extends RuntimeException {
    public JobAlreadyExistException(String message) {
        super(message);
    }
}
