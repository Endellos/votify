package com.example.votify.presentation.dtos.proposalsDTOs;

public class NewContactInfoDTO {

    private String email;
    private Long subthemeId;

    private Boolean subscribeToNewsletter;

    public NewContactInfoDTO(String email, Long subthemeId) {
        this.email = email;
        this.subthemeId = subthemeId;
    }

    public String getEmail() {
        return email;
    }

    public Long getSubthemeId() {
        return subthemeId;
    }

    public Boolean getSubscribeToNewsletter() {
        return subscribeToNewsletter;
    }

    public void setSubscribeToNewsletter(Boolean subscribeToNewsletter) {
        this.subscribeToNewsletter = subscribeToNewsletter;
    }
}
