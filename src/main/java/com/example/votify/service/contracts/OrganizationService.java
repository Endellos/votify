package com.example.votify.service.contracts;

import com.example.votify.domain.user.Organization;

import java.time.LocalDateTime;

public interface OrganizationService {

    Organization getOrganizationById(Long id);

    void blockOrganization(Long id, Boolean block, long blockExpirationTime);
}
