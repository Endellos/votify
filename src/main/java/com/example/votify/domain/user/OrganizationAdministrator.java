package com.example.votify.domain.user;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

@Entity
@DiscriminatorValue("DISC_ORG_ADMIN")

public class OrganizationAdministrator extends User{
    @OneToOne
    private Organization organization;

    public OrganizationAdministrator() {
    }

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
