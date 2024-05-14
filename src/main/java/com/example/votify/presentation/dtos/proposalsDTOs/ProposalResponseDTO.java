package com.example.votify.presentation.dtos.proposalsDTOs;

import java.time.LocalDateTime;

public class ProposalResponseDTO {


    private Long id;

    private String contactEmail;

    private String description;

    private String imageUrl;

    private LocalDateTime creationTime;

    private Long subthemeId;




    public ProposalResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(LocalDateTime creationTime) {
        this.creationTime = creationTime;
    }


    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Long getSubthemeId() {
        return subthemeId;
    }

    public void setSubthemeId(Long subthemeId) {
        this.subthemeId = subthemeId;
    }

    @Override
    public String toString() {
        return "ProposalResponseDTO{" +
                "id=" + id +
                ", contactEmail='" + contactEmail + '\'' +
                ", description='" + description + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", creationTime=" + creationTime +
                ", subthemeId=" + subthemeId +
                '}';
    }
}
