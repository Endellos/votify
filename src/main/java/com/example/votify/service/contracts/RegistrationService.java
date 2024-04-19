package com.example.votify.service.contracts;

import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.User;

public interface RegistrationService {
    void createOrganizationAndAdmin(String orgName, String fName, String lName, String password, String username);

    void createFacilitator(String fName, String lName, String email, Long organizationId);
}
