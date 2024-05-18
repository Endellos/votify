package com.example.votify.presentation.controllers.mvc;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.presentation.viewModels.FlowViewModel;
import com.example.votify.presentation.viewModels.SubthemeViewModel;
import com.example.votify.service.contracts.ProjectService;
import com.example.votify.service.contracts.SubthemeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/{projectId}")
public class SubthemeController {
    private final SubthemeService subthemeService;
    private final ProjectService projectService;

    public SubthemeController(SubthemeService subthemeService, ProjectService projectService) {
        this.subthemeService = subthemeService;
        this.projectService = projectService;
    }

    @GetMapping("/create-subtheme")
    public String createSubtheme(@PathVariable("projectId") int projectId) {
        return "/createProject/create-subtheme";
    }

    @GetMapping("/subthemes")
    public String getSubthemes(@PathVariable("projectId") Long projectId, Model model) {
        try {
            Project project = projectService.getProjectById(projectId);
            List<Subtheme> subthemes = subthemeService.getSubthemeAndFlows(project.getId());
            System.out.println("Subthemes: " + subthemes); // Debugging
            List<SubthemeViewModel> subthemeViewModels = subthemes
                    .stream()
                    .map(subtheme -> {
                        List<FlowViewModel> flowViewModels = subtheme.getFlows()
                                .stream()
                                .map(Flow::fromDomain)
                                .toList();

                        SubthemeViewModel subthemeViewModel = subtheme.fromDomain();
                        subthemeViewModel.setFlows(flowViewModels);
                        return subthemeViewModel;
                    })
                    .toList();

            System.out.println("Subtheme View Models: " + subthemeViewModels); // Debugging

            model.addAttribute("subthemes", subthemeViewModels);
            model.addAttribute("projectName", project.getName());
            model.addAttribute("projectId", project.getId());
            return "/project/subthemesForProject";
        } catch (EntityNotFoundException e) {
            model.addAttribute("errorCode", 404);
            model.addAttribute("errorMessage", e.getMessage());
            return "error";
        }
    }

}
