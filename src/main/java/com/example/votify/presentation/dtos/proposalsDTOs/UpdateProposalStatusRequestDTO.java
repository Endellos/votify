package com.example.votify.presentation.dtos.proposalsDTOs;

public class UpdateProposalStatusRequestDTO {


    private Long proposalId;

    private String proposalStatus;


    public UpdateProposalStatusRequestDTO() {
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
