package com.example.votify.service.impl;

import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationType;
import com.example.votify.domain.user.User;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.OrganizationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;

    private Logger logger= LoggerFactory.getLogger(OrganizationServiceImpl.class);


    @Autowired
    private final UserRepository userRepository;


    public OrganizationServiceImpl(OrganizationRepository organizationRepository,  UserRepository userRepository) {
        this.organizationRepository = organizationRepository;

        this.userRepository = userRepository;
    }


    @Override
    public void registerOrganizationWithAdministrator(Organization org, OrganizationAdministrator orgAdmin) {
        // seperation of concerns
        org.setOrganisationAdministrator(orgAdmin);
        orgAdmin.setOrganization(org);
        userRepository.save(orgAdmin);
        organizationRepository.save(org);
    }


    @Override
    public Organization getOrganizationById(Long id) {
        return organizationRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Organization not found!"));
    }

    @Override
    public void blockOrganization(Long id, Boolean blocked, long blockExpirationTime) {
        Organization organization = organizationRepository.findById(id).orElse(null);
        assert organization != null;
        organization.setBlockStatus(blocked);
        organization.setBlockExpirationTime(LocalDateTime.now().plusDays(blockExpirationTime));
        organizationRepository.save(organization);
    }

    @Override
    public void updateOrganization(Organization organization, String description, OrganizationType orgType) {
        organization.setDescription(description);
        organization.setOrganizationType(orgType);
        organizationRepository.save(organization);

    }

    @Override
    public List<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteOrganization(Long id) {

        // Find the organization
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Organization not found!"));
        // Now delete the organization
        organizationRepository.deleteById(id);
    }



    @Override
    public void unblockOrganization(Long id) {
        Organization organization = organizationRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Organization not found!"));
        organization.setBlockStatus(false);
        organization.setBlockExpirationTime(null);
        organizationRepository.save(organization);
    }
}
