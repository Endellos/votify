package com.example.votify.presentation.dtos.proposalsDTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class CreateProposalRequestDTO {

    private Long projectId;

    @NotNull(message = "Email must be provided!")
    @NotBlank(message = "Email can't be empty")
    @Email(message = "Email format is wrong e.g: example@email.com")
    private String email;

    @NotNull(message = "Description must be provided!")
    @NotBlank(message = "Description can't be empty")
    private String description;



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


    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
}
