package com.example.votify.exceptions;

public class ProposalContentNotAcceptableException extends RuntimeException {
    public ProposalContentNotAcceptableException(String message) {
        super(message);
    }
}
