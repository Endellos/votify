package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.idea.ProposalStatus;
import com.example.votify.exceptions.CommentNotFoundException;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.exceptions.ProposalNotFoundException;
import com.example.votify.presentation.dtos.proposalsDTOs.*;
import com.example.votify.service.contracts.EmailService;
import com.example.votify.service.contracts.ProjectService;
import com.example.votify.service.contracts.ProposalService;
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


    private Logger logger = LoggerFactory.getLogger(ProposalRestController.class);


    private final ProjectService projectService;

    public ProposalRestController(ProposalService proposalService, ProjectService projectService) {
        this.proposalService = proposalService;
        this.projectService = projectService;
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProposalResponseDTO>> getAllProposalsOfProject(@PathVariable Long projectId) {

        try {

            projectService.getProjectById(projectId);

            logger.info("Loading Proposals of a project...");
            List<ProposalResponseDTO> responseDTOS = proposalService.getAllProposalsOfProject(projectId);
            System.out.println("Data:" + responseDTOS);
            if (responseDTOS.isEmpty())
                return ResponseEntity.noContent().build();
            return ResponseEntity.ok(responseDTOS);

        } catch (ProjectNotFoundException e) {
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


    @PostMapping("")
    public ResponseEntity<ProposalResponseDTO> addNewProposal(@RequestBody @Valid CreateProposalRequestDTO requestDTO) {


        try {

            ProposalResponseDTO responseDTO = proposalService.addProposal(requestDTO.getProjectId(),
                    requestDTO.getEmail(), requestDTO.getDescription());

            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);


        } catch (ProjectNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            System.out.println("Exception : " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @PatchMapping("/{proposalId}")
    public ResponseEntity<ProposalResponseDTO> updateProposalStatus(@RequestBody UpdateProposalStatusRequestDTO requestDTO, @PathVariable Long proposalId) {

        if (!proposalId.equals(requestDTO.getProposalId()))
            return ResponseEntity.status(HttpStatus.CONFLICT).build();

        try {
            ProposalResponseDTO responseDTO = proposalService.updateProposalStatus(proposalId,
                    ProposalStatus.valueOf(requestDTO.getProposalStatus()));

            return ResponseEntity.ok(responseDTO);
        } catch (ProposalNotFoundException e) {
            return ResponseEntity.notFound().build();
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


        try {
            proposalService.createContactInfo(newContactInfoDTO.getEmail(), newContactInfoDTO.getSubthemeId());
            proposalService.sendEmailAskingForProposal(newContactInfoDTO.getEmail(), newContactInfoDTO.getSubthemeId());
            return ResponseEntity.ok().build();
        } catch (EntityNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
