package com.example.votify.domain.user;

import jakarta.persistence.*;
/**
 * creates a facilitator user within an organization.
 * inherit from the User class and includes an association with an organization.
 */
@Entity
@DiscriminatorValue("ROLE_ORG_FACILITATOR")
public class Facilitator extends User {
    @ManyToOne
    @JoinColumn(name = "organization_id", unique = false, foreignKey = @ForeignKey)
    private Organization organization;

    @Override
    public UserRole getRole() {
        return UserRole.FACILITATOR;
    }

    @Override
    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }
}