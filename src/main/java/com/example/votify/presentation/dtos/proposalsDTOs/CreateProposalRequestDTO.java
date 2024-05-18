package com.example.votify.presentation.dtos.proposalsDTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

public class CreateProposalRequestDTO {

    private Long subthemeId;

    @NotNull(message = "Email must be provided!")
    @NotBlank(message = "Email can't be blank")
    @Email(message = "Email format is wrong e.g: example@email.com")
    private String email;

    @NotNull(message = "Description must be provided!")
    @NotBlank(message = "Description can't be blank")
    private String description;

    private MultipartFile image;

    public CreateProposalRequestDTO() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public Long getSubthemeId() {
        return subthemeId;
    }

    public void setSubthemeId(Long subthemeId) {
        this.subthemeId = subthemeId;
    }

    public MultipartFile getImage() {
        return image;
    }

    public void setImage(MultipartFile image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "CreateProposalRequestDTO{" +
                "subthemeId=" + subthemeId +
                ", email='" + email + '\'' +
                ", description='" + description + '\'' +
                ", image=" + image +
                '}';
    }
}
