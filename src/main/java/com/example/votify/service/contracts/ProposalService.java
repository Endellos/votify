package com.example.votify.service.contracts;

import com.example.votify.domain.idea.ProposalStatus;
import com.example.votify.presentation.dtos.proposalsDTOs.CommentResponseDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.ProposalResponseDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface ProposalService {


    List<ProposalResponseDTO> getAllProposals();

//    List<ProposalResponseDTO> getAllProposalsOfProject(Long projectId);

    ProposalResponseDTO getProposalById(Long id);

    ProposalResponseDTO addProposal(Long projectId, String contactEmail, String description);


    ProposalResponseDTO updateProposalStatus(Long proposalId, ProposalStatus proposalStatus);

    void deleteProposal(Long proposalId);

    List<CommentResponseDTO> getCommentsOfProposal(Long proposalId);

    void deleteComment(Long email);

    CommentResponseDTO addComment(Long proposalId, String email, String commentTxt);

    void createContactInfo(String email, Long subthemeId);

    void sendEmailAskingForProposal(String email, Long subthemeId);
}
