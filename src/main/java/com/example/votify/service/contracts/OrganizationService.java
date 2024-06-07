package com.example.votify.service.contracts;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.OrganizationType;

import java.util.List;

public interface OrganizationService {

    void registerOrganizationWithAdministrator(Organization org, OrganizationAdministrator orgAdmin);

    Organization getOrganizationById(Long id);

    void blockOrganization(Long id, Boolean blocked, long daysBlocked);

    void updateOrganization(Organization organization, String description, OrganizationType orgType);

    List<Organization> getAllOrganizations();

    void deleteOrganization(Long id);

    void unblockOrganization(Long id);
}
