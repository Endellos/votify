package com.example.votify.presentation.controllers.mvc;


import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.InstallationService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/installation")
public class InstallationController {

    private final InstallationService installationService;

    public InstallationController(InstallationService installationService) {
        this.installationService = installationService;
    }


    @GetMapping
    public String allInstallationsForOrg(@AuthenticationPrincipal CustomUser userDetails, Model model) {

        model.addAttribute("installations", installationService.getAllInstallationsForOrg(userDetails.getOrganizationId()));
        return "start-installation";
    }

    @GetMapping("/{installationId}")
    public String installationDetails(@PathVariable("installationId") long installationId, Model model) {
        model.addAttribute("flows", installationService.getFlowsForInstallation(installationId));
        return "select-start-flow";
    }
}
