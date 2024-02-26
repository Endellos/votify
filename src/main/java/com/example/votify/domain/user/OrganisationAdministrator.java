package com.example.votify.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

@Entity
public class OrganisationAdministrator extends User{


    @OneToOne
    private Organization organization;
}
