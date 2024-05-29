package com.example.votify.service.impl;

import com.example.votify.domain.user.Organization;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.service.contracts.VotifyAdminService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VotifyAdminImpl implements VotifyAdminService {

    private final OrganizationService organizationService;

    public VotifyAdminImpl(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @Override
    public List<Organization> getOrganizations() {
        return null;
    }
}
