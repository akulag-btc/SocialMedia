package com.btc.socialmedia.exception;

public class UserIsEmptyException extends RuntimeException {
    public UserIsEmptyException(String message) {
        super(message);
    }
}
