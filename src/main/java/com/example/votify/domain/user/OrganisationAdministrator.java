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

    @Override
    public Organization getOrganization() {
        return this.organization;
    }

    @OneToOne
    private Organization organization;






    public void setOrganization(Organization organization) {
        this.organization = organization;
    }
}
