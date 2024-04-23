package com.example.votify.exceptions;

public class FlowNotFoundException extends RuntimeException{
    public FlowNotFoundException(String message) {
        super(message);
    }
}
