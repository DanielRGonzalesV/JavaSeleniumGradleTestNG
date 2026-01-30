package org.example.exceptions;

public class PageOperationException extends RuntimeException {

    public PageOperationException(String message) {
        super(message);
    }

    public PageOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
