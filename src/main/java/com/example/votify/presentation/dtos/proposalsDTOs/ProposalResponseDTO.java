package com.example.votify.presentation.dtos.proposalsDTOs;

import com.example.votify.domain.idea.ContactInfo;
import com.example.votify.domain.idea.ProposalStatus;

import java.time.LocalDateTime;

public class ProposalResponseDTO {
    private Long id;

    private String contactEmail;

    private String description;

    private ProposalStatus proposalStatus;

    private LocalDateTime creationTime;

    private int likeNumber;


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

    public ProposalStatus getProposalStatus() {
        return proposalStatus;
    }

    public void setProposalStatus(ProposalStatus proposalStatus) {
        this.proposalStatus = proposalStatus;
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(LocalDateTime creationTime) {
        this.creationTime = creationTime;
    }

    public int getLikeNumber() {
        return likeNumber;
    }

    public void setLikeNumber(int likeNumber) {
        this.likeNumber = likeNumber;
    }


    @Override
    public String toString() {
        return "ProposalResponseDTO{" +
                "id=" + id +
                ", contactInfo=" + contactEmail +
                ", description='" + description + '\'' +
                ", proposalStatus=" + proposalStatus +
                ", proposalStart=" + creationTime +
                ", likeNumber=" + likeNumber +
                '}';
    }
}
