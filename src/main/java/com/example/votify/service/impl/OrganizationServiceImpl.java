package com.example.votify.service.impl;

import com.example.votify.domain.user.Organization;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.service.contracts.OrganizationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrganizationServiceImpl implements OrganizationService {


    OrganizationRepository organizationRepository;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    @Override
    public Organization getOrganizationById(Long id) {
        return organizationRepository.findById(id).orElse(null);
    }

    @Override
    public void blockOrganization(Long id, Boolean block, long blockExpirationTime) {
        Organization organization = organizationRepository.findById(id).orElse(null);
        assert organization != null;
        organization.setBlocked(block);
        organization.setBlockExpirationTime(LocalDateTime.now().plusDays(blockExpirationTime));
        organizationRepository.save(organization);

    }
}
