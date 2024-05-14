package com.example.votify.exceptions;

public class InteractionSessionNotFoundException extends RuntimeException {
    public InteractionSessionNotFoundException(String message) {
        super(message);
    }
}
