package com.example.votify.presentation.viewModels;

public class FacilitatorViewModel {
    private String username;

    public FacilitatorViewModel(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
