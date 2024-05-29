package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.user.Organization;
import com.example.votify.presentation.dtos.organizationsDTOs.OrganizationDTO;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.service.contracts.VotifyAdminService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/votify-admin")
public class VotifyAdminRestController {


    private final VotifyAdminService votifyAdminService;
    private final OrganizationService organizationService;
    private final ModelMapper modalMapper;

    public VotifyAdminRestController(VotifyAdminService votifyAdminService, OrganizationService organizationService, ModelMapper modalMapper) {
        this.votifyAdminService = votifyAdminService;
        this.organizationService = organizationService;
        this.modalMapper = modalMapper;
    }


    @GetMapping
    public ResponseEntity<List<OrganizationDTO>> getAllOrgs() {
        List<Organization> organizations = organizationService.getAllOrganizations();
        List<OrganizationDTO> organizationDTOS =
                organizations.stream().map(org -> modalMapper.map(org, OrganizationDTO.class)).toList();
        if (organizations.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(organizationDTOS, HttpStatus.OK);
        }


    }
}
