package com.example.votify.service.contracts;

import com.example.votify.domain.user.Organization;

public interface OrganizationService {

    Organization getOrganizationById(Long id);
}
