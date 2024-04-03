package com.example.votify.presentation.controllers.rest;


import com.example.votify.domain.user.Organization;
import com.example.votify.presentation.dtos.organizationsDTOs.BlockOrganizationRequestDTO;
import com.example.votify.service.contracts.OrganizationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/organizations")
public class OrganizationRestController {


    private final OrganizationService organizationService;
    private final Logger logger;

    public OrganizationRestController(OrganizationService organizationService) {
        this.organizationService = organizationService;
        this.logger = LoggerFactory.getLogger(OrganizationRestController.class);

    }


    @PatchMapping("/{id}/block")
    public ResponseEntity<Void> blockOrganization(@PathVariable Long id, @RequestBody BlockOrganizationRequestDTO requestDTO) {

        Organization organization = organizationService.getOrganizationById(id);
        if (organization == null) {
            return ResponseEntity.notFound().build();
        }


        organizationService.blockOrganization(id, requestDTO.getBlocked(), requestDTO.getDaysBlocked());
        return ResponseEntity.noContent().build();


    }


}
