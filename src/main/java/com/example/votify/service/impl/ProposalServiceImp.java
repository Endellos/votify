package com.example.votify.service.impl;

import com.example.votify.domain.idea.Comment;
import com.example.votify.domain.idea.ContactInfo;
import com.example.votify.domain.idea.Proposal;
import com.example.votify.domain.idea.ProposalStatus;
import com.example.votify.domain.project.Project;
import com.example.votify.exceptions.CommentNotFoundException;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.exceptions.ProposalNotFoundException;
import com.example.votify.persistance.*;
import com.example.votify.presentation.dtos.proposalsDTOs.CommentResponseDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.ProposalResponseDTO;
import com.example.votify.service.contracts.EmailService;
import com.example.votify.service.contracts.ProposalService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProposalServiceImp implements ProposalService {

    @Value("${domain}")
    String domain ;

    private final ProposalRepository proposalRepository;

    private final ContactInfoRepository contactInfoRepository;
    private final CommentsRepository commentsRepository;

    private final SubthemeRepository subthemeRepository;
    private final EmailService emailService;
    private final ModelMapper modelMapper;

    public ProposalServiceImp(ProposalRepository proposalRepository, ContactInfoRepository contactInfoRepository, CommentsRepository commentsRepository, SubthemeRepository subthemeRepository, EmailService emailService, ModelMapper modelMapper) {
        this.proposalRepository = proposalRepository;
        this.contactInfoRepository = contactInfoRepository;
        this.commentsRepository = commentsRepository;
        this.subthemeRepository = subthemeRepository;
        this.emailService = emailService;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ProposalResponseDTO> getAllProposals() {
        return List.of();
    }

//    @Override
//    @Transactional
//    public List<ProposalResponseDTO> getAllProposalsOfProject(Long projectId) {
//        List<Proposal> proposals = proposalRepository.findAllByProjectId(projectId);
//        return proposals.stream().map(proposal -> modelMapper.map(proposal, ProposalResponseDTO.class)).toList();
//    }

    @Override
    public ProposalResponseDTO getProposalById(Long id) {
        Proposal proposal = proposalRepository.findById(id).orElseThrow(() -> new ProposalNotFoundException("Proposal Not Found!"));
        return modelMapper.map(proposal, ProposalResponseDTO.class);
    }

    @Override
    public ProposalResponseDTO addProposal(Long projectId, String contactEmail, String description) {



        Proposal proposal = new Proposal();
        proposal.setDescription(description);
        proposal.setProposalStatus(ProposalStatus.PENDING);
        proposal.setCreationTime(LocalDateTime.now());
        proposal.setLikeNumber(0);
        proposal.setContactEmail(contactEmail);


        return modelMapper.map(proposalRepository.save(proposal), ProposalResponseDTO.class);
    }

    @Override
    public ProposalResponseDTO updateProposalStatus(Long proposalId, ProposalStatus proposalStatus) {
        Proposal proposal = proposalRepository.findById(proposalId).orElseThrow(() -> new ProposalNotFoundException("Proposal Not Found!"));
        proposal.setProposalStatus(proposalStatus);

        return modelMapper.map(proposalRepository.save(proposal), ProposalResponseDTO.class);
    }

    @Override
    public void deleteProposal(Long proposalId) {
        Proposal proposal = proposalRepository.findById(proposalId).orElseThrow(() -> new ProposalNotFoundException("Proposal Not Found!"));
        proposalRepository.delete(proposal);
    }

    @Override
    public List<CommentResponseDTO> getCommentsOfProposal(Long proposalId) {

        return commentsRepository.findCommentByProposalId(proposalId).stream().map(comment ->
                modelMapper.map(comment, CommentResponseDTO.class)).toList();

    }

    @Override
    public void deleteComment(Long commentId) {
        Comment comment = commentsRepository.findById(commentId).orElseThrow(() -> new CommentNotFoundException("Comment Not Found!"));
        commentsRepository.delete(comment);

    }

    @Override
    public CommentResponseDTO addComment(Long proposalId, String email, String commentTxt) {

        Proposal proposal = proposalRepository.findById(proposalId).orElseThrow(()
                -> new ProposalNotFoundException("Proposal Not Found!"));
        Comment comment = new Comment();
        comment.setEmail(email);
        comment.setText(commentTxt);
        comment.setProposal(proposal);

        return modelMapper.map(commentsRepository.save(comment), CommentResponseDTO.class);
    }

    @Override
    public void createContactInfo(String email, Long subthemeId) {

      var subtheme =   subthemeRepository.findById(subthemeId).orElseThrow(() -> new EntityNotFoundException("Subtheme Not Found!"));
        contactInfoRepository.save(new ContactInfo(email, subtheme));
    }

    @Override
    public void sendEmailAskingForProposal(String email, Long subthemeId) {
        String subject = "Proposal Request";
        String link = String.format("%s/proposal?email=%s&subthemeId=%d", domain, email, subthemeId);
        String message = "Thank you for your interest in our project. We want to hear about your ideas. Please submit your proposal to " + link;

        emailService.sendEmail(email, subject, message);
    }


}
