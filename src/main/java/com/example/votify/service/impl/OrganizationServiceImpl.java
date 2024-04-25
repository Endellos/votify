package com.example.votify.service.impl;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationType;
import com.example.votify.domain.user.UserRole;
import com.example.votify.exceptions.OrganizationNotFoundException;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.viewmodel.OrganizationRegisterViewModel;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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
    public void registerOrganizationWithAdministrator(OrganizationRegisterViewModel organizationRegisterViewModel) {
        OrganizationAdministrator organizationAdministrator = new OrganizationAdministrator();
        organizationAdministrator.setFirstName(organizationRegisterViewModel.getFirstName());
        organizationAdministrator.setLastName(organizationRegisterViewModel.getLastName());
        organizationAdministrator.setRole(UserRole.ORG_ADMIN);
        organizationAdministrator.setBlockStatus(Boolean.FALSE);

        Organization organization = new Organization();
        organization.setName(organizationRegisterViewModel.getOrganizationName());
        // we need to add the type from a drpdown or something
        organization.setOrganizationType(OrganizationType.stringToOrganizationType(organizationRegisterViewModel.getOrganizationType()));
        organization.setOrganisationAdministrator(organizationAdministrator);
        organization.setBlockStatus(Boolean.FALSE);

        organizationRepository.save(organization);
        userRepository.save(organizationAdministrator);

    }


    @Override
    public Organization getOrganizationById(Long id) {
        return organizationRepository.findById(id).orElseThrow(() -> new OrganizationNotFoundException("Organization is not found"));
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
        organization.setDescription(description);
        organization.setOrganizationType(OrganizationType.stringToOrganizationType(orgType));
        organizationRepository.save(organization);
    }

    @Override
    public Organization getAndAdminOrganizationById(Long organizationId) {
        return organizationRepository.findOrganizationWithAdmin(organizationId);
    }


    /**
     * Changes the password for the specified user.
     *
     * @param id           the ID of the user whose password is to be changed
     * @param newPassword  the new password to set
     * @throws IllegalArgumentException if the user is not found, the new password is empty,
     *                                  less than 8 characters long, same as the old password,
     *                                  same as the user's first name or last name, or does not meet
     *                                  the password complexity requirements
     */
//    @Override
//    public void changePassword(Long id, String newPassword) {
//        OrganizationAdministrator organizationAdministrator = (OrganizationAdministrator) userRepository.findByOrganizationId(id).orElse(null);
//        if (newPassword == null || newPassword.isEmpty()) {
//            throw new IllegalArgumentException("Password cannot be empty");
//        }
//
//        if (newPassword.length() < 8 ||
//                newPassword.equals(organizationAdministrator.getPassword()) ||
//                newPassword.equals(organizationAdministrator.getFirstName()) ||
//                newPassword.equals(organizationAdministrator.getLastName()) ||
//                !isPasswordValid(newPassword)) {
//            throw new IllegalArgumentException("Invalid new password");
//        }
//
//        organizationAdministrator.setPassword(newPassword);
//        userRepository.save(organizationAdministrator);
//    }

    /**
     * Checks if the provided password meets the password complexity requirements.
     *
     * @param password the password to be validated
     * @return {@code true} if the password meets the complexity requirements, {@code false} otherwise
     */
    private boolean isPasswordValid(String password) {
        String regex = "^(?=.*[0-9])(?=.*[a-zA-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }


}
