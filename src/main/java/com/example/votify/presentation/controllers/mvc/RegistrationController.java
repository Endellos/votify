package com.example.votify.presentation.controllers.mvc;

import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.presentation.viewModels.FacilitatorRegisterViewModel;
import com.example.votify.presentation.viewModels.RegistrationViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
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
        return "/organization/organization-register";
    }

    @PostMapping
    public String addOrganization(RegistrationViewModel registrationViewModel) {
        registrationService.createOrganizationAndAdmin(
                registrationViewModel.getOrgName(),
                registrationViewModel.getFirstName(),
                registrationViewModel.getLastName(),
                registrationViewModel.getPassword(),
                registrationViewModel.getEmail());
        return "/organization/organisation-login";
    }

    @GetMapping("/facilitator")
    public String registerFacilitator(Model model) {

        FacilitatorRegisterViewModel registrationViewModel = new FacilitatorRegisterViewModel();
        model.addAttribute("facilitator", registrationViewModel);
        return "/organization/facilitator-register";
    }

    @PostMapping("/facilitator")
    public String addFacilitator(@ModelAttribute("facilitator")@Valid FacilitatorRegisterViewModel registrationViewModel, BindingResult bindingResult, @AuthenticationPrincipal CustomUser customUser, Model model) {


        if (bindingResult.hasErrors()) {
            model.addAttribute("error", bindingResult.getFieldError().getDefaultMessage());
            return "/organization/facilitator-register";
        }

        try {
            registrationService.createFacilitator(
                    registrationViewModel.getFirstName(),
                    registrationViewModel.getLastName(),
                    registrationViewModel.getEmail(),
                    customUser.getOrganizationId());
        } catch (EntityNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error";
        }


        return "redirect:/organization/facilitators";
    }

}
