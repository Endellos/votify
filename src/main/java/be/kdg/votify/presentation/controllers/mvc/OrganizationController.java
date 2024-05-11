package be.kdg.votify.presentation.controllers.mvc;
import be.kdg.votify.domain.user.Organization;
import be.kdg.votify.domain.user.OrganizationAdministrator;
import be.kdg.votify.domain.user.User;
import be.kdg.votify.presentation.viewModels.FacilitatorViewModel;
import be.kdg.votify.presentation.viewModels.OrganizationRegisterViewModel;
import be.kdg.votify.presentation.viewModels.OrganizationViewModel;
import be.kdg.votify.security.CustomUser;
import be.kdg.votify.service.contracts.OrganizationService;
import be.kdg.votify.service.contracts.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/organization")
public class OrganizationController {
    private final OrganizationService organizationService;
    private final UserService userService;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    public OrganizationController(OrganizationService organizationService, UserService userService) {
        this.organizationService = organizationService;
        this.userService = userService;
    }


    @GetMapping
    public String getOrganization(Model model, @AuthenticationPrincipal CustomUser user) {
        final Organization organization = organizationService.getOrganizationById(user.getOrganizationId());
        model.addAttribute("organization", new OrganizationViewModel(organization.getName(), organization.getDescription()));
        return "/organization/organization";
    }

    @GetMapping("/facilitators")
    public String getFacilitator(Model model, @AuthenticationPrincipal CustomUser user){
        final List<User> facilitators = userService.getFacilitatorsByOrganization(user.getOrganizationId());
        final List<FacilitatorViewModel> facilitatorViewModels = facilitators
                .stream()
                .map(f -> new FacilitatorViewModel(f.getUsername())).toList();

        final Organization organization = organizationService.getOrganizationById(user.getOrganizationId());
        model.addAttribute("organization", new OrganizationViewModel(organization.getName(), organization.getDescription()));
        model.addAttribute("facilitators", facilitatorViewModels);
        return "/organization/organization-facilitators";
    }


    @PostMapping("/register")
    public String registerOrganizationWithAdministrator(
            @Valid OrganizationRegisterViewModel organizationRegisterViewModel, BindingResult errors) {

        if (errors.hasErrors()) {
            logger.error(errors.toString());
            return "/organization/organization-register";
        }

        organizationService.registerOrganizationWithAdministrator(
                new Organization(
                        organizationRegisterViewModel.getOrganizationName(),
                        organizationRegisterViewModel.getOrganizationType()
                ),
                new OrganizationAdministrator(
                        organizationRegisterViewModel.getFirstName(),
                        organizationRegisterViewModel.getLastName(),
                        organizationRegisterViewModel.getEmail(),
                        organizationRegisterViewModel.getPassword()
                )
        );
        return "/organization/organization-register";
    }



}
