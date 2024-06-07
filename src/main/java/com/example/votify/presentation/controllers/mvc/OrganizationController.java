package com.example.votify.presentation.controllers.mvc;
import com.example.votify.domain.user.Organization;
import com.example.votify.domain.user.OrganizationAdministrator;
import com.example.votify.domain.user.User;
import com.example.votify.presentation.viewModels.FacilitatorViewModel;
import com.example.votify.presentation.viewModels.OrganizationRegisterViewModel;
import com.example.votify.presentation.viewModels.OrganizationViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.service.contracts.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/statistics")
    public String getStatistics(Model model,@AuthenticationPrincipal CustomUser user ){
        model.addAttribute("organizationName", organizationService.getOrganizationById(user.getOrganizationId()).getName());
        return "/organization/organization-statistics";
    }

    @GetMapping
    public String getOrganization(Model model, @AuthenticationPrincipal CustomUser user) {
        final Organization organization = organizationService.getOrganizationById(user.getOrganizationId());
        model.addAttribute("organization", new OrganizationViewModel(organization.getName(), organization.getDescription(),organization.getOrganizationType().name()));
        return "/organization/organization";
    }

    @GetMapping("/facilitators")
    public String getFacilitator(Model model, @AuthenticationPrincipal CustomUser user){
        final List<User> facilitators = userService.getFacilitatorsByOrganization(user.getOrganizationId());
        final List<FacilitatorViewModel> facilitatorViewModels = facilitators
                .stream()
                .map(f -> new FacilitatorViewModel(f.getUsername())).toList();

        final Organization organization = organizationService.getOrganizationById(user.getOrganizationId());
        model.addAttribute("organization", new OrganizationViewModel(organization.getName(), organization.getDescription(),organization.getOrganizationType().name()));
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

//    Votify Admin view
    @GetMapping("/all-organizations")
    public String allOrgs(Model model) {
        model.addAttribute("organizations", organizationService.getAllOrganizations());
        return "organization/all-organizations";
    }

    @GetMapping("/all-organizations/{id}")
    public String oneOrg(Model model, @PathVariable Long id) {
        var org = organizationService.getOrganizationById(id);
        if (org == null) {
            model.addAttribute("errorCode", "404");
            model.addAttribute("errorMessage", "Organization not found!");
            return "error";
        }
        model.addAttribute("organization", org);  // Pass the retrieved organization to the view
        return "organization/one-organization.html";
    }

    @GetMapping("/statistics-admin")
    public String getStatisticsAdmin(){
        return "/statistics";
    }

}
