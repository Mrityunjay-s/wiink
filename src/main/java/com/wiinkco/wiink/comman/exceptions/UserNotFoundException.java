package com.wiinkco.wiink.comman.exceptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException() {
        super("Resource Not Found");
    }
    public UserNotFoundException(String message) {
        super(message);
    }
}

