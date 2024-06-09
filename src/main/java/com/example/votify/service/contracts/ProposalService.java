package com.example.votify.service.contracts;

import com.example.votify.domain.idea.Proposal;
import com.example.votify.presentation.dtos.proposalsDTOs.CommentResponseDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.ProposalResponseDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutionException;

public interface ProposalService {


    List<ProposalResponseDTO> getAllProposals();

    List<ProposalResponseDTO> getAllProposalsOfSubtheme(Long subtheme);

    ProposalResponseDTO getProposalById(Long id);

    ProposalResponseDTO addProposal(Long subtheme, String contactEmail, String description, MultipartFile picUrl) throws IOException, ExecutionException, InterruptedException;

    void deleteProposal(Long proposalId);

    List<CommentResponseDTO> getCommentsOfProposal(Long proposalId);

    void deleteComment(Long email);

    CommentResponseDTO addComment(Long proposalId, String email, String commentTxt);

    void createContactInfo(String email, Long flowId);

    void sendEmailAskingForProposal(String email, Long flowId);

    boolean isUsersOrganizationOwnerOfProposal(Long organizationId, Long proposalId);

    List<Proposal> getProposalsByOrganizationId(Long organizationId);
}
