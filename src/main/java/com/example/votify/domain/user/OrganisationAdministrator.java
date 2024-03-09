package com.example.votify.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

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

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }
}
