package com.example.votify.service.contracts;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.presentation.viewModels.OrganizationRegisterViewModel;

import java.util.List;

public interface OrganizationService {

    void registerOrganizationWithAdministrator(Organization org, OrganizationAdministrator orgAdmin);

    Organization getOrganizationById(Long id);

    void blockOrganization(Long id, Boolean blocked, long daysBlocked);

    void updateOrganization(Organization organization, String description, String orgType);
//    void changePassword(Long id, String newPassword);
    List<Organization> getAllOrganizations();

    void deleteOrganization(Long id);

    void unblockOrganization(Long id);
}
