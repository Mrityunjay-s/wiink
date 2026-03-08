package com.wiinkco.wiink.comman.exceptions;

public class ResourceExistsException extends RuntimeException {
    public ResourceExistsException() {
        super("Resource already exist");
    }
    public ResourceExistsException(String message) {
        super(message);
    }
}
