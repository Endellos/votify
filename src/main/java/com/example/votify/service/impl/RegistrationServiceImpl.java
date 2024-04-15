package com.example.votify.service.impl;

import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.UserRole;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.RegistrationService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistrationServiceImpl implements RegistrationService {
    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public RegistrationServiceImpl(OrganizationRepository organizationRepository, UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.organizationRepository = organizationRepository;
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }


    @Override
    @Transactional
    public void createOrganizationAndAdmin(String orgName, String fName, String lName, String password, String username) {
        // Create Organization
        Organization organization = new Organization();
        organization.setName(orgName);
        organization.setBlockStatus(false);

        // Create OrganizationAdministrator
        OrganizationAdministrator organizationAdministrator = new OrganizationAdministrator();
        organizationAdministrator.setOrganization(organization);
        organizationAdministrator.setFirstName(fName);
        organizationAdministrator.setLastName(lName);
        organizationAdministrator.setBlocked(false);
        organizationAdministrator.setRole(UserRole.ORG_ADMIN);
        organizationAdministrator.setUsername(username);
        organizationAdministrator.setPassword(bCryptPasswordEncoder.encode(password));

        // Save OrganizationAdministrator first
        userRepository.save(organizationAdministrator);

        // Set OrganizationAdministrator to Organization
        organization.setOrganisationAdministrator(organizationAdministrator);

        // Save Organization
        organizationRepository.save(organization);
    }

}
