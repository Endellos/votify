package com.example.votify.presentation.dtos.proposalsDTOs;

import com.example.votify.domain.idea.Comment;
import com.example.votify.domain.idea.ContactInfo;
import com.example.votify.domain.idea.ProposalStatus;
import com.example.votify.domain.idea.Report;
import com.example.votify.domain.project.Project;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import java.time.LocalDateTime;
import java.util.List;

public class UpdateProposalRequestDTO {


    private Long proposalId;

    private String proposalStatus;


    public UpdateProposalRequestDTO() {
    }

    public Long getProposalId() {
        return proposalId;
    }

    public void setProposalId(Long proposalId) {
        this.proposalId = proposalId;
    }

    public String getProposalStatus() {
        return proposalStatus;
    }

    public void setProposalStatus(String proposalStatus) {
        this.proposalStatus = proposalStatus;
    }
}
