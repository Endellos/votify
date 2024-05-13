package com.example.votify.presentation.controllers.mvc;


import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.Installation;
import com.example.votify.exceptions.OrganizationNotFoundException;
import com.example.votify.presentation.viewModels.FlowViewModel;
import com.example.votify.presentation.viewModels.InstallationViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.FlowService;
import com.example.votify.service.contracts.InstallationService;
import com.example.votify.service.contracts.OrganizationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/installation")
public class InstallationController {

    private final InstallationService installationService;
    private final FlowService flowService;
    private Logger logger = LoggerFactory.getLogger(InstallationController.class);

    public InstallationController(InstallationService installationService, FlowService flowService) {
        this.installationService = installationService;
        this.flowService = flowService;
    }

    @GetMapping
    public String allInstallationsForOrg(@AuthenticationPrincipal CustomUser userDetails, Model model) {
        model.addAttribute("installations", installationService.getAllInstallationsForOrg(userDetails.getOrganizationId()));
        return "/organization/organization-installations";
    }

    @GetMapping("/select")
    public String allInstallationsForOrgToSelect(@AuthenticationPrincipal CustomUser userDetails, Model model) {
        model.addAttribute("installations", installationService.getAllInstallationsForOrg(userDetails.getOrganizationId()));
        return "start-installation";
    }


    @GetMapping("/{installationId}")
    public String flowsPerInstallation(@PathVariable("installationId") long installationId, Model model) {
        final List<Flow> flows = installationService.getFlowsByInstallationId(installationId);
        model.addAttribute("flows", flows);
        model.addAttribute("installationId", installationId);
        logger.info(flows.toString());
        return "select-start-flow";
    }

    @GetMapping("/{installationId}/flow/{flowId}")
    public String showQuestions() {
        return "/project/questionare";
    }

    @GetMapping("/details/{installationId}")
    public String installationDetails(@PathVariable long installationId, Model model, @AuthenticationPrincipal CustomUser userDetails) {
        List<Flow> allFlowsForOrg = flowService.getAllFlowsForOrg(userDetails.getOrganizationId());
        final List<Flow> flowsForInstallation = installationService.getFlowsByInstallationId(installationId);
//        List<Flow> flowsForInstallation = installationService.getInstallationWithFlows(installationId).getFlows();

        model.addAttribute("installation", installationService.getInstallationById(installationId).fromDomain());
        model.addAttribute("allFlowsForOrg", allFlowsForOrg.stream().map(Flow::fromDomain).toList());
        model.addAttribute("flowsForInstallation", flowsForInstallation.stream().map(Flow::fromDomain).toList());
        return "/organization/installation-details";
    }

    @GetMapping("/add")
    public String addInstallation(@AuthenticationPrincipal CustomUser userDetails, Model model) {
        model.addAttribute("installation", new InstallationViewModel());
        return "/organization/add-installation";
    }

    @PostMapping("/add")
    public String addInstallation(@AuthenticationPrincipal CustomUser userDetails, @Valid InstallationViewModel installationViewModel, BindingResult errors) {
        if (errors.hasErrors()) {
            logger.error(errors.toString());
            return "/organization/add-installation";
        }
        try {
            installationService.addInstallation(installationViewModel.toDomain(), userDetails.getOrganizationId());
        }catch (OrganizationNotFoundException e){
            logger.error(e.getMessage());
            return "/organization/add-installation";
        }
        return "redirect:/installation";
    }
}
