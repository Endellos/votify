package com.example.votify.presentation.controllers.mvc;

import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.viewmodel.OrganizationRegisterViewModel;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/organization")
public class OrganizationController {

    private final OrganizationService organizationService;

    @Autowired
    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @GetMapping("/organization")
    public String getOrganization() {
        return "organization";
    }


    @PostMapping("/register")
    public String registerOrganization(
            @Valid OrganizationRegisterViewModel organizationRegisterViewModel, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            // handle the error here
        }
        organizationService.registerOrganizationWithAdministrator(organizationRegisterViewModel);
        return "organization-register";
    }


}
