package com.example.votify.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

import java.time.LocalDateTime;

@Entity
public class OrganisationAdministrator extends User{

    public OrganisationAdministrator() {
    }
    @Override
    public UserRole getRole() {
        return UserRole.ORG_ADMIN;
    }

    @OneToOne
    private Organization organization;


    public OrganisationAdministrator(String firstName, String lastName, LocalDateTime dob, String username, String password, Boolean isBlocked, Organization organization) {
        super(firstName, lastName, dob, username, password, isBlocked);
        this.organization = organization;
    }

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }
}
