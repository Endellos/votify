package com.example.votify.presentation.dtos.proposalsDTOs;

public class NewContactInfoDTO {

    private String email;
    private Long subthemeId;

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
}
