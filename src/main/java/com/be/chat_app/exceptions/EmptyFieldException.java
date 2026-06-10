package com.be.chat_app.exceptions;

import org.springframework.http.HttpStatus;



public class EmptyFieldException extends RuntimeException {

    private final HttpStatus httpStatus;

    public EmptyFieldException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getStatus() {
        return httpStatus;
    }
}
