package com.example.votify.presentation.controllers.rest;

import com.example.votify.exceptions.*;
import com.example.votify.presentation.dtos.proposalsDTOs.*;
import com.example.votify.service.contracts.*;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/proposals")
public class ProposalRestController {

    private final ProposalService proposalService;

    private final SubthemeService subthemeService;


    private final Logger logger;


    public ProposalRestController(ProposalService proposalService, SubthemeService subthemeService) {
        this.proposalService = proposalService;
        this.subthemeService = subthemeService;
        this.logger = LoggerFactory.getLogger(ProposalRestController.class);
    }

    @GetMapping("/subtheme/{subthemeId}")
    public ResponseEntity<List<ProposalResponseDTO>> getAllProposalsOfSubtheme(@PathVariable Long subthemeId) {

        try {

            subthemeService.getSubthemeById(subthemeId);

            logger.info("Loading Proposals of a subtheme...");
            List<ProposalResponseDTO> responseDTOS = proposalService.getAllProposalsOfSubtheme(subthemeId);
            if (responseDTOS.isEmpty())
                return ResponseEntity.noContent().build();
            return ResponseEntity.ok(responseDTOS);

        } catch (SubthemeNotFoundException | ProjectNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("{proposalId}")
    public ResponseEntity<ProposalResponseDTO> getProposal(@PathVariable Long proposalId) {


        try {


            ProposalResponseDTO responseDTO = proposalService.getProposalById(proposalId);
            return ResponseEntity.ok(responseDTO);

        } catch (ProjectNotFoundException | ProposalNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }


    @PostMapping(value = "/add", consumes = "multipart/form-data")
    public ResponseEntity<ProposalResponseDTO> addNewProposal(@ModelAttribute @Valid CreateProposalRequestDTO requestDTO) {

        try {
            logger.info("Adding new proposal: {}",requestDTO);
            ProposalResponseDTO responseDTO = proposalService.addProposal(
                    requestDTO.getSubthemeId(),
                    requestDTO.getEmail(),
                    requestDTO.getDescription(),
                    requestDTO.getImage()
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

        } catch (SubthemeNotFoundException e) {
            logger.info("Subtheme Not Found");
            return ResponseEntity.notFound().build();
        } catch (ProposalContentNotAcceptableException e) {
            logger.info("Proposal Content Not Acceptable");
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
        } catch (Exception e) {
            logger.info("Exception : {}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }


    @DeleteMapping("/{proposalId}")
    public ResponseEntity<Void> deleteProposal(@PathVariable Long proposalId) {

        try {
            proposalService.deleteProposal(proposalId);
            return ResponseEntity.noContent().build();
        } catch (ProposalNotFoundException e) {
            return ResponseEntity.notFound().build();
        }

    }


    @GetMapping("/{proposalId}/comments")
    public ResponseEntity<List<CommentResponseDTO>> getAllCommentsOfProposals(@PathVariable Long proposalId) {

        try {
            proposalService.getProposalById(proposalId);
            List<CommentResponseDTO> responseDTOS = proposalService.getCommentsOfProposal(proposalId);

            if (responseDTOS.isEmpty())
                return ResponseEntity.noContent().build();
            System.out.println("Results ::" + responseDTOS.size());
            return ResponseEntity.ok(responseDTOS);
        } catch (ProposalNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{proposalId}/comments")
    public ResponseEntity<CommentResponseDTO> addCommentToProposal(@RequestBody @Valid CreateCommentRequestDTO requestDTO, @PathVariable Long proposalId) {

        try {

            CommentResponseDTO responseDTO = proposalService.addComment(proposalId, requestDTO.getEmail(), requestDTO.getCommentTxt());
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

        } catch (ProposalNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }

    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteCommentToProposal(@PathVariable Long commentId) {

        try {

            proposalService.deleteComment(commentId);
            return ResponseEntity.noContent().build();

        } catch (CommentNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        FieldError::getDefaultMessage,
                        (existingValue, newValue) -> existingValue + ";" + newValue
                ));

        return ResponseEntity.badRequest().body(errors);
    }


    @PostMapping("/contact-info")
    public ResponseEntity<Void> createContactInfo(@RequestBody NewContactInfoDTO newContactInfoDTO) {
        if (newContactInfoDTO.getSubscribeToNewsletter()) {


            try {
                proposalService.createContactInfo(newContactInfoDTO.getEmail(), newContactInfoDTO.getFlowId());

            } catch (EntityNotFoundException e) {
                logger.error(e.getMessage());
                return ResponseEntity.badRequest().build();
            }
        }
        proposalService.sendEmailAskingForProposal(newContactInfoDTO.getEmail(), newContactInfoDTO.getFlowId());
        return ResponseEntity.ok().build();
    }
}
