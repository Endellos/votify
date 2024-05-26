package com.example.votify.exceptions;
import org.springframework.security.core.AuthenticationException;



public class OrganizationBlockedException extends AuthenticationException {

    public OrganizationBlockedException(String s) {
        super(s);
    }
}

