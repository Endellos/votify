package com.example.votify.presentation.controllers.mvc;

import com.example.votify.domain.user.Organization;
import com.example.votify.presentation.viewModels.FacilitatorRegisterViewModel;
import com.example.votify.presentation.viewModels.RegistrationViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.RegistrationService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegistrationController {
    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping
    public String registerOrganization(Model model) {
        RegistrationViewModel registrationViewModel = new RegistrationViewModel();
        model.addAttribute("organization", registrationViewModel);
        return "organization-register";
    }

    @PostMapping
    public String addOrganization(RegistrationViewModel registrationViewModel) {
        registrationService.createOrganizationAndAdmin(
                registrationViewModel.getOrgName(),
                registrationViewModel.getFirstName(),
                registrationViewModel.getLastName(),
                registrationViewModel.getPassword(),
                registrationViewModel.getUsername());
        return "organisation-login";
    }

    @GetMapping("/facilitator")
    public String registerFacilitator(Model model) {

        FacilitatorRegisterViewModel registrationViewModel = new FacilitatorRegisterViewModel();
        model.addAttribute("facilitator", registrationViewModel);
        return "facilitator-register";
    }

    @PostMapping("/facilitator")
    public String addFacilitator(FacilitatorRegisterViewModel registrationViewModel, @AuthenticationPrincipal CustomUser customUser) {
        registrationService.createFacilitator(
                registrationViewModel.getFirstName(),
                registrationViewModel.getLastName(),
                registrationViewModel.getEmail(),
                customUser.getOrganizationId());
        return "redirect:/";
    }

}
