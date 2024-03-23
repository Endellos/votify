package com.example.votify.presentation.controllers.rest;


import com.example.votify.domain.user.Organization;
import com.example.votify.presentation.dtos.organizationsDTOs.BlockOrganizationRequestDTO;
import com.example.votify.service.contracts.OrganizationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;


@RestController
@RequestMapping("/api/organizations")
public class OrganizationRestController {


    private final OrganizationService service;
    private final Logger logger;

    public OrganizationRestController(OrganizationService service) {
        this.service = service;
        this.logger = LoggerFactory.getLogger(OrganizationRestController.class);

    }


    @PatchMapping("/{id}/block")
    public ResponseEntity<Void> blockOrganization(@PathVariable Long id, @RequestBody BlockOrganizationRequestDTO requestDTO) {

        Organization organization = service.getOrganizationById(id);
        if (organization == null) {
            return ResponseEntity.notFound().build();
        }


        service.blockOrganization(id, requestDTO.getBlocked(), requestDTO.getDaysBlocked());
        return ResponseEntity.noContent().build();


    }


}
