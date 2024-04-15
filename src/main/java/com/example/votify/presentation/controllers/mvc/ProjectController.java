package com.example.votify.presentation.controllers.mvc;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.ProjectStatus;
import com.example.votify.presentation.viewModels.ProjectViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.OrganizationService;
import com.example.votify.service.contracts.ProjectService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final ProjectService projectService;

    private final OrganizationService organizationService;

    public ProjectController(ProjectService projectService, OrganizationService organizationService) {
        this.projectService = projectService;
        this.organizationService = organizationService;
    }

    @GetMapping("/create")
    public String createProject(Model model) {
        model.addAttribute("project", new ProjectViewModel());
        return "create-project";
    }

    @GetMapping
    public String allProjects(Model model, @AuthenticationPrincipal CustomUser userDetails) {
        List<Project> projects = projectService.getAllProjects(organizationService.getOrganizationById(userDetails.getOrganizationId()));

        List<ProjectViewModel> projectViewModels = new ArrayList<>();
        for (Project project : projects) {
            ProjectViewModel projectViewModel = new ProjectViewModel();
            projectViewModel.setName(project.getName());
            projectViewModel.setDescription(project.getDescription());
            projectViewModel.setDeadline(project.getDeadline());
            projectViewModels.add(projectViewModel);
        }

        model.addAttribute("projects", projectViewModels);

        return "all-projects";
    }



    @PostMapping("/create")
    public String createProject(@ModelAttribute("project") @Valid ProjectViewModel projectViewModel, BindingResult bindingResult, @AuthenticationPrincipal CustomUser userDetails) {

        if (bindingResult.hasErrors()) {
            // If validation errors exist, return to the form with the error details
            logger.error(bindingResult.toString());
            return "create-project";
        }

        // Convert the view model to your entity and save it using your ProjectService
        Project project = projectService.createNewProject(new Project(projectViewModel.getName(),
                projectViewModel.getDescription(), LocalDate.now(), projectViewModel.getDeadline(),
                ProjectStatus.ONGOING, organizationService.getOrganizationById(userDetails.getOrganizationId())));

        logger.info(project.toString());

        // Redirect to a success page or another appropriate view
        return "redirect:/" + project.getId() + "/create-subtheme";
    }
}
