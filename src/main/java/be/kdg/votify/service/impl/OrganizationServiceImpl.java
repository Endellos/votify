package be.kdg.votify.service.impl;
import be.kdg.votify.persistance.OrganizationRepository;
import be.kdg.votify.persistance.UserRepository;
import be.kdg.votify.service.contracts.OrganizationService;
import be.kdg.votify.domain.user.OrganizationAdministrator;
import be.kdg.votify.domain.user.Organization;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository, UserRepository userRepository) {
        this.organizationRepository = organizationRepository;
        this.userRepository = userRepository;
    }



    @Override
    public void registerOrganizationWithAdministrator(Organization org,  OrganizationAdministrator orgAdmin) {
        // seperation of concerns
        org.setOrganisationAdministrator(orgAdmin);
        orgAdmin.setOrganization(org);
        userRepository.save(orgAdmin);
        organizationRepository.save(org);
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

    @Override
    public void updateOrganization(Organization organization, String description, String orgType) {

    }
}
