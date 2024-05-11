package com.example.votify.service.impl;

import com.example.votify.domain.idea.Comment;
import com.example.votify.domain.idea.ContactInfo;
import com.example.votify.domain.idea.Proposal;
import com.example.votify.domain.idea.ProposalStatus;
import com.example.votify.domain.project.Project;
import com.example.votify.exceptions.CommentNotFoundException;
import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.exceptions.ProposalNotFoundException;
import com.example.votify.persistance.CommentsRepository;
import com.example.votify.persistance.ContactInfoRepository;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.persistance.ProposalRepository;
import com.example.votify.presentation.dtos.proposalsDTOs.CommentResponseDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.ProposalResponseDTO;
import com.example.votify.service.contracts.ProposalService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProposalServiceImp implements ProposalService {

    private final ProposalRepository proposalRepository;
    private final ProjectRepository projectRepository;
    private final ContactInfoRepository contactInfoRepository;
    private final CommentsRepository commentsRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public ProposalServiceImp(ProposalRepository repository, ProjectRepository projectRepository, ContactInfoRepository contactInfoRepository, CommentsRepository commentsRepository, ModelMapper modelMapper) {
        this.proposalRepository = repository;
        this.projectRepository = projectRepository;
        this.contactInfoRepository = contactInfoRepository;
        this.commentsRepository = commentsRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ProposalResponseDTO> getAllProposals() {
        return List.of();
    }

    @Override
    @Transactional
    public List<ProposalResponseDTO> getAllProposalsOfProject(Long projectId) {
        List<Proposal> proposals = proposalRepository.findAllByProjectId(projectId);
        return proposals.stream().map(proposal -> modelMapper.map(proposal, ProposalResponseDTO.class)).toList();
    }

    @Override
    public ProposalResponseDTO getProposalById(Long id) {
        Proposal proposal = proposalRepository.findById(id).orElseThrow(() -> new ProposalNotFoundException("Proposal Not Found!"));
        return modelMapper.map(proposal, ProposalResponseDTO.class);
    }

    @Override
    public ProposalResponseDTO addProposal(Long projectId, String contactEmail, String description) {

        Project project = projectRepository.findById(projectId).orElseThrow(() ->
                new ProjectNotFoundException("Project Not Found!"));

        ContactInfo contactInfo = contactInfoRepository.findByEmail(contactEmail).orElseGet(() ->
                contactInfoRepository.save(new ContactInfo(contactEmail)));


        Proposal proposal = new Proposal();
        proposal.setDescription(description);
        proposal.setProposalStatus(ProposalStatus.PENDING);
        proposal.setCreationTime(LocalDateTime.now());
        proposal.setLikeNumber(0);
        proposal.setContactInfo(contactInfo);
        proposal.setProject(project);

        return modelMapper.map(proposalRepository.save(proposal), ProposalResponseDTO.class);
    }

    @Override
    public ProposalResponseDTO updateProposalStatus(Long proposalId, ProposalStatus proposalStatus) {
        Proposal proposal = proposalRepository.findById(proposalId).orElseThrow(() -> new ProposalNotFoundException("Proposal Not Found!"));
        proposal.setProposalStatus(proposalStatus);

        ProposalResponseDTO responseDTO = modelMapper.map(proposalRepository.save(proposal), ProposalResponseDTO.class);
        responseDTO.setContactInfo(proposal.getContactInfo().getEmail());
        return responseDTO;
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
        comment.setCommentTxt(commentTxt);
        comment.setProposal(proposal);

        return modelMapper.map(commentsRepository.save(comment), CommentResponseDTO.class);
    }

}
