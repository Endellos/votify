package com.example.votify.presentation.controllers.mvc;


import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.InstallationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private Logger logger= LoggerFactory.getLogger(InstallationController.class);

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
        var flows = installationService.getInstallationWithFlows(installationId).getFlows();
        model.addAttribute("flows", flows);
        model.addAttribute("installationId", installationId);
        logger.info(flows.toString());
        return "select-start-flow";
    }
}
