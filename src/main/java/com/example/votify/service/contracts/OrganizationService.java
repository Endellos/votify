package com.example.votify.service.contracts;
import com.example.votify.domain.user.Organization;
import com.example.votify.viewmodel.OrganizationRegisterViewModel;

public interface OrganizationService {

    void registerOrganizationWithAdministrator(OrganizationRegisterViewModel organizationRegisterViewModel);

    Organization getOrganizationById(Long id);

    void blockOrganization(Long id, Boolean blocked, long daysBlocked);

    void updateOrganization(Organization organization, String description, String orgType);

    Organization getAndAdminOrganizationById(Long organizationId);

//    void changePassword(Long id, String newPassword);
}
