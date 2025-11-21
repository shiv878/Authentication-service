package com.authservice.exception;

public class UserCredentialInvalid extends RuntimeException{

    public UserCredentialInvalid(String message) {
        super(message);
    }
}
