package com.example.votify.domain.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
/**
 * this class platform administrator user.
 * it extends from the User class. Platform administrators do not belong to a specific organization. it is basically the super admin
 *
 */
@Entity
@DiscriminatorValue("ROLE_PLATFORM_ADMIN")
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
