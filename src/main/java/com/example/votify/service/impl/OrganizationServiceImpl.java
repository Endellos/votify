package com.example.votify.service.impl;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationType;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.viewmodel.OrganizationRegisterViewModel;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import static com.example.votify.domain.user.UserRole.*;
import static java.lang.Boolean.*;


@Service
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository, UserRepository userRepository) {
        this.organizationRepository = organizationRepository;
        this.userRepository = userRepository;
    }



    @Override
    public void registerOrganizationWithAdministrator(OrganizationRegisterViewModel organizationRegisterViewModel) {
        OrganizationAdministrator organizationAdministrator = new OrganizationAdministrator();
        organizationAdministrator.setFirstName(organizationRegisterViewModel.getFirstName());
        organizationAdministrator.setLastName(organizationRegisterViewModel.getLastName());
        organizationAdministrator.setRole(ORG_ADMIN);
        organizationAdministrator.setBlockStatus(FALSE);

        Organization organization = new Organization();
        organization.setName(organizationRegisterViewModel.getOrganizationName());
        // we need to add the type from a drpdown or something
        organization.setOrganizationType(OrganizationType.stringToOrganizationType(organizationRegisterViewModel.getOrganizationType()));
        organization.setOrganisationAdministrator(organizationAdministrator);
        organization.setBlockStatus(FALSE);

        organizationRepository.save(organization);
        userRepository.save(organizationAdministrator);

    }

    @Override
    public Organization getOrganizationById(Long id) {
        return organizationRepository.findById(id).orElse(null);
    }

    @Override
    public void blockOrganization(Long id, Boolean blocked, long blockExpirationTime) {
        Organization organization = organizationRepository.findById(id).orElse(null);
        assert organization != null;
        organization.setBlockStatus(blocked);
        organization.setBlockExpirationTime(LocalDateTime.now().plusDays(blockExpirationTime));
        organizationRepository.save(organization);

    }
}
