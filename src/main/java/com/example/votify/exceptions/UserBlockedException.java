package com.example.votify.Exceptions;


import org.springframework.security.core.AuthenticationException;

public class UserBlockedException extends AuthenticationException {


    public UserBlockedException(String s) {
        super(s);
    }
}
