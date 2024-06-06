package com.example.votify.domain.user;

import jakarta.persistence.*;
/**
 * represents an organization administrator user.
 * Inherits from the User class and includes an association with an organization.
 */
@Entity
@DiscriminatorValue("DISC_ORG_ADMIN")
public class OrganizationAdministrator extends User {
    @OneToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public OrganizationAdministrator() {}

    public OrganizationAdministrator(String firstName, String lastName, String email, String password) {
        super(firstName, lastName, email, password);
    }

    @Override
    public UserRole getRole() {
        return UserRole.ORG_ADMIN;
    }

    @Override
    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }
}
