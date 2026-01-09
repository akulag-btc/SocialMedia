package com.btc.socialmedia.exception;

public class PostIsEmptyException extends RuntimeException {
    public PostIsEmptyException(String message) {
        super(message);
    }
}
