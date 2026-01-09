package com.btc.socialmedia.exception;

public class UserPasswordExistAlreadyException extends RuntimeException {
    public UserPasswordExistAlreadyException(String message) {
        super(message);
    }
}
