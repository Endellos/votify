package com.example.votify.domain.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
@DiscriminatorValue("ROLE_ORG_FACILITATOR")

public class Facilitator extends User{

    @ManyToOne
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
