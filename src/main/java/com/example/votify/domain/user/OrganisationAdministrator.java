package com.example.votify.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

@Entity
public class OrganisationAdministrator extends User{

//Can an organisation have more than 1 admin
    @OneToOne
    private Organization organization;
}
