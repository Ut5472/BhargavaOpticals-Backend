package com.bhargava.opticalshop.exception;

import org.springframework.http.HttpStatus;

public class PersistenceException extends ApiException {

    public PersistenceException(String message, Throwable cause) {
        super(HttpStatus.INTERNAL_SERVER_ERROR, message, cause);
    }
}
