package com.example.votify.exceptions;

public class ProposalNotFoundException extends RuntimeException {
    public ProposalNotFoundException(String s) {
        super(s);
    }
}
