package com.example.votify.presentation.controllers.mvc;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.ProjectStatus;
import com.example.votify.presentation.viewModels.AllProjectsViewModel;
import com.example.votify.presentation.viewModels.ProjectViewModel;
import com.example.votify.security.CustomUser;
import com.example.votify.service.contracts.GoogleCloudStorageBucketRestService;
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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final ProjectService projectService;
    private final OrganizationService organizationService;
    private final GoogleCloudStorageBucketRestService googleCloudStorageBucketRestService;

    public ProjectController(ProjectService projectService,
                             OrganizationService organizationService,
                             GoogleCloudStorageBucketRestService googleCloudStorageBucketRestService) {
        this.projectService = projectService;
        this.organizationService = organizationService;
        this.googleCloudStorageBucketRestService = googleCloudStorageBucketRestService;
    }


    @GetMapping("/create")
    public String createProject(Model model) {
        model.addAttribute("project", new ProjectViewModel());
        return "/createProject/create-project";
    }

    @GetMapping
    public String allProjects(Model model, @AuthenticationPrincipal CustomUser userDetails) {
        List<Project> projects = projectService.getAllProjects(
                organizationService.getOrganizationById(userDetails.getOrganizationId()));

        List<AllProjectsViewModel> projectViewModels = new ArrayList<>();
        for (Project project : projects) {
            AllProjectsViewModel projectViewModel = new AllProjectsViewModel(project.getId(),
                    project.getName(), project.getImageUrl());
            projectViewModels.add(projectViewModel);
        }

        model.addAttribute("projects", projectViewModels);

        return "/project/all-projects";
    }




    @PostMapping("/create")
    public String createProject(@ModelAttribute("project") @Valid ProjectViewModel projectViewModel,
                                BindingResult bindingResult,
                                @AuthenticationPrincipal CustomUser userDetails) throws ExecutionException, InterruptedException {

        CompletableFuture<String> publicUrl = null;
        if (bindingResult.hasErrors()) {
            logger.error(bindingResult.toString());
            return "/createProject/create-project";
        }

        if (projectViewModel.getImage() != null && !projectViewModel.getImage().isEmpty()) {
            publicUrl = googleCloudStorageBucketRestService.uploadFile(projectViewModel.getImage());
        }

        String imageUrl = null;
        if (publicUrl != null) {
            try {
                imageUrl = publicUrl.get();
            } catch (Exception e) {
                logger.error("Error retrieving public URL from CompletableFuture: " + e.getMessage());
            }
        }

        Project project = projectService.createNewProject(new Project(projectViewModel.getName(),
                projectViewModel.getDescription(), LocalDate.now(), projectViewModel.getDeadline(),
                ProjectStatus.ONGOING, organizationService.getOrganizationById(userDetails.getOrganizationId()), imageUrl));

        return "redirect:/" + project.getId() + "/create-subtheme";
    }

}
