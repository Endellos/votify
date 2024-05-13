package com.example.votify.presentation.controllers.rest;

import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.presentation.dtos.proposalsDTOs.NewContactInfoDTO;
import com.example.votify.service.contracts.EmailService;
import com.example.votify.service.contracts.ProposalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/proposals")
public class ProposalRestController {

    private final ProposalService proposalService;

    private final EmailService emailService;

    private Logger logger= LoggerFactory.getLogger(ProposalRestController.class);




    public ProposalRestController(ProposalService proposalService, EmailService emailService) {
        this.proposalService = proposalService;
        this.emailService = emailService;
    }
    @PostMapping("/contact-info")
    public ResponseEntity<Void> createContactInfo(@RequestBody NewContactInfoDTO newContactInfoDTO) {
       try {
              proposalService.createContactInfo(newContactInfoDTO.getEmail(), newContactInfoDTO.getSubthemeId());
              return ResponseEntity.ok().build();
         } catch (EntityNotFoundException e) {
           logger.error(e.getMessage());
              return ResponseEntity.badRequest().build();
       }
    }
}
