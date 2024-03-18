package com.example.votify.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.Transient;

@Entity
public class PlatformAdmin extends User{


    @Transient
    public Organization organization;
    @Override
    public UserRole getRole() {
        return UserRole.PLATFORM_ADMIN;
    }

    @Override
    public Organization getOrganization() {
        return null;
    }


}
