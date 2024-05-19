package com.example.votify.service.impl;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.Organization;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.OrganizationService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository, UserRepository userRepository) {
        this.organizationRepository = organizationRepository;
        this.userRepository = userRepository;
    }



    @Override
    public void registerOrganizationWithAdministrator(Organization org,  OrganizationAdministrator orgAdmin) {
        // seperation of concerns
        org.setOrganisationAdministrator(orgAdmin);
        orgAdmin.setOrganization(org);
        userRepository.save(orgAdmin);
        organizationRepository.save(org);
    }


    @Override
    public Organization getOrganizationById(Long id) {
        return organizationRepository.findById(id).orElse(null);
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
    public void updateOrganization(Organization organization, String description, String orgType) {

    }

    @Override
    public List<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }
}
