package com.example.votify.presentation.controllers.mvc;

import com.example.votify.presentation.viewModels.FlowViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.FlowService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping()
public class FlowController {

    private final FlowService flowService;

    public FlowController(FlowService flowService) {
        this.flowService = flowService;
    }

    @GetMapping("{projectId}/create-flows")
    public String createFlows(@PathVariable int projectId, Model model){
        FlowViewModel flowViewModel = new FlowViewModel();
        model.addAttribute("flow", flowViewModel);
        model.addAttribute("projectId", projectId);
        return "/createProject/create-flows";
    }

    @GetMapping("{projectId}/{flowId}/add-questions")
    public String addQuestions(@PathVariable int projectId, @PathVariable int flowId, Model model){
        model.addAttribute("flowId", flowId);
        return "/createProject/add-questions";
    }

    @GetMapping("/flows")
    public String getFlowsForOrg(Model model, @AuthenticationPrincipal CustomUser customUser){

        model.addAttribute("flows", flowService.getAllFlowsForOrg(customUser.getOrganizationId()));
        return "/flows";
    }



}
