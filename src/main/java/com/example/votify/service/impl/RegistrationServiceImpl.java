package com.example.votify.service.impl;

import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.EmailService;
import com.example.votify.service.contracts.RegistrationService;
import com.example.votify.service.contracts.TokenService;
import com.example.votify.domain.user.Facilitator;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.UserRole;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    @Value("${domain}")
    String domain ;
    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final EmailService emailService;

    private final TokenService tokenService;

    public RegistrationServiceImpl(OrganizationRepository organizationRepository, UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder, EmailService emailService, TokenService tokenService) {
        this.organizationRepository = organizationRepository;
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.emailService = emailService;
        this.tokenService = tokenService;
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

    @Override
    @Transactional
    public void createFacilitator(String fName, String lName, String email, Long organizationId) {
        // Create Facilitator
        Organization organization = organizationRepository.findById(organizationId).orElseThrow(() -> new EntityNotFoundException("Organization not found"));
        Facilitator facilitator = new Facilitator();
        facilitator.setOrganization(organization);
        facilitator.setFirstName(fName);
        facilitator.setLastName(lName);
        facilitator.setUsername(email);
        facilitator.setRole(UserRole.FACILITATOR);
        facilitator.setBlocked(false);


        // Save Facilitator
        var user = userRepository.save(facilitator);

        // Generate token
        var token = tokenService.saveToken(user.getId());

        // Send email to user



        String subject = "Votify Account Activation";
        String link = "%s/set-password?token=%s&facilitatorId=%d".formatted(domain, token.getToken(), user.getId());

        String message = "Hello %s,\n Click on the link to activate your account: %s".formatted(fName, link);
        emailService.sendEmail(email, subject, message);

    }

}
