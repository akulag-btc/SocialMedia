package com.btc.socialmedia.exception;

public class UserEmailAlreadyExsistException extends RuntimeException {
    public UserEmailAlreadyExsistException(String message) {
        super(message);
    }
}
