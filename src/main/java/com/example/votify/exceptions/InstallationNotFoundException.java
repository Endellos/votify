package com.example.votify.exceptions;

public class InstallationNotFoundException extends RuntimeException {
    public InstallationNotFoundException(String message) {
        super(message);
    }
}
