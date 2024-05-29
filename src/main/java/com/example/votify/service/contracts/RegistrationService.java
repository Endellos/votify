package com.example.votify.service.contracts;

public interface RegistrationService {
    void createOrganizationAndAdmin(String orgName, String fName, String lName, String password, String username);

    void createFacilitator(String fName, String lName, String email, Long organizationId);
}
