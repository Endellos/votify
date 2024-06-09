package com.example.votify.service.impl;

import com.example.votify.domain.idea.Comment;
import com.example.votify.domain.idea.ContactInfo;
import com.example.votify.domain.idea.Proposal;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.exceptions.*;
import com.example.votify.persistance.*;
import com.example.votify.presentation.dtos.proposalsDTOs.CommentResponseDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.ProposalResponseDTO;
import com.example.votify.service.contracts.*;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

import static com.google.cloud.vision.v1.Likelihood.POSSIBLE_VALUE;
import static com.google.cloud.vision.v1.Likelihood.UNLIKELY_VALUE;

@Service
public class ProposalServiceImp implements ProposalService {

    private static final double TEXT_MODERATION_THRESHOLD = 0.3;

    @Value("${domain}")
    private String domain;

    private final ProposalRepository proposalRepository;

    private final ContactInfoRepository contactInfoRepository;
    private final CommentsRepository commentsRepository;

    private final VisionService visionService;
    private final TextModerateService textModerateService;
    private final GoogleCloudStorageBucketRestService storageBucketRestService;


    private final SubthemeRepository subthemeRepository;
    private final EmailService emailService;
    private final ModelMapper modelMapper;

    private final OrganizationRepository organizationRepository;


    private final Logger logger;

    public ProposalServiceImp(ProposalRepository proposalRepository, ContactInfoRepository contactInfoRepository, CommentsRepository commentsRepository, VisionService visionService, TextModerateService textModerateService, GoogleCloudStorageBucketRestService storageBucketRestService, SubthemeRepository subthemeRepository, EmailService emailService, ModelMapper modelMapper, OrganizationRepository organizationRepository) {
        this.proposalRepository = proposalRepository;
        this.contactInfoRepository = contactInfoRepository;
        this.commentsRepository = commentsRepository;
        this.visionService = visionService;
        this.textModerateService = textModerateService;
        this.storageBucketRestService = storageBucketRestService;
        this.subthemeRepository = subthemeRepository;
        this.emailService = emailService;
        this.modelMapper = modelMapper;
        this.organizationRepository = organizationRepository;

        this.logger = LoggerFactory.getLogger(ProposalServiceImp.class);
    }

    @Override
    public List<ProposalResponseDTO> getAllProposals() {
        return proposalRepository
                        .findAll()
                        .stream()
                        .map((proposal -> modelMapper.map(proposal, ProposalResponseDTO.class))).toList();
    }

    @Override
    @Transactional
    public List<ProposalResponseDTO> getAllProposalsOfSubtheme(Long subtheme) {
        List<Proposal> proposals = proposalRepository.findAllBySubthemeId(subtheme);
        return proposals.stream().map(proposal -> modelMapper.map(proposal, ProposalResponseDTO.class)).toList();
    }

    @Override
    public ProposalResponseDTO getProposalById(Long id) {
        Proposal proposal = proposalRepository.findById(id)
                .orElseThrow(() -> new ProposalNotFoundException("Proposal Not Found!"));
        return modelMapper.map(proposal, ProposalResponseDTO.class);
    }

    @Override
    public ProposalResponseDTO addProposal(Long subthemeId, String contactEmail, String description, MultipartFile image) throws IOException, ExecutionException, InterruptedException {


        double visionResult = image != null ? visionService.detectSafeSearch(image) : 0;
        double avgTextModerationConf = textModerateService.moderateText(description);
        logger.info("Vision adults value: {}", visionResult);
        logger.info("Moderate Text conf value: {}", avgTextModerationConf);

        if (visionResult > UNLIKELY_VALUE || avgTextModerationConf > TEXT_MODERATION_THRESHOLD) {

            throw new ProposalContentNotAcceptableException("Proposal Description or Image violates " +
                    "the terms and conditions of out platform!");
        }


        String picUrl = storageBucketRestService.uploadFile(image).get();


        Subtheme subtheme = subthemeRepository.findById(subthemeId)
                .orElseThrow(() -> new SubthemeNotFoundException("Not Found Exception!"));

        Proposal proposal = new Proposal();
        proposal.setSubtheme(subtheme);
        proposal.setDescription(description);
        proposal.setImageUrl(picUrl);
        proposal.setCreationTime(LocalDateTime.now());
        proposal.setContactEmail(contactEmail);
        ProposalResponseDTO responseDTO = modelMapper.map(proposalRepository.save(proposal), ProposalResponseDTO.class);
        responseDTO.setSubthemeId(subthemeId);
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
        comment.setText(commentTxt);
        comment.setProposal(proposal);

        return modelMapper.map(commentsRepository.save(comment), CommentResponseDTO.class);
    }

    @Override
    public void createContactInfo(String email, Long flowId) {
        var subtheme = subthemeRepository.findByFlowId(flowId).orElseThrow(() -> new EntityNotFoundException("Subtheme Not Found!"));
        contactInfoRepository.save(new ContactInfo(email, subtheme));
    }

    @Override
    public void sendEmailAskingForProposal(String email, Long flowId) {
        final Subtheme subtheme = subthemeRepository.findByFlowId(flowId).orElseThrow(() -> new SubthemeNotFoundException("Subtheme not found"));
        String subject = "Proposal Request";
        String link = String.format("%s/proposal/add?email=%s&subthemeId=%d", domain, email, subtheme.getId());
        String message = String.format("Thank you for your interest in our project. We want to hear about your ideas. Please submit your proposal to: \n %s ", link);

        emailService.sendEmail(email, subject, message);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isUsersOrganizationOwnerOfProposal(Long organizationId, Long proposalId) {
//      find org
        var org = organizationRepository.findWithProjectsById(organizationId).orElseThrow(() -> new EntityNotFoundException("Organization Not Found!"));
        return org.getProjects().stream()
                .flatMap(project -> project.getSubthemes().stream())
                .flatMap(subtheme -> subtheme.getProposals().stream())
                .anyMatch(proposal -> proposal.getId().equals(proposalId));

    }

    @Override
    @Transactional(readOnly = true)
    public List<Proposal> getProposalsByOrganizationId(Long organizationId) {
        var org = organizationRepository.findWithProjectsById(organizationId).orElseThrow(() -> new EntityNotFoundException("Organization Not Found!"));

        List<Proposal> proposals = org.getProjects().stream()
                .flatMap(project -> project.getSubthemes().stream())
                .flatMap(subtheme -> subtheme.getProposals().stream())
                .collect(Collectors.toList());

        return proposals;

    }


}
