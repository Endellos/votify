package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.ProjectStatus;
import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.presentation.DTOs.ProjectDTOs.NewProjectDTO;
import com.example.votify.presentation.DTOs.ProjectDTOs.ProjectDTO;
import com.example.votify.service.contracts.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/projects")
public class ProjectRestController {

    private final ProjectService projectService;

    public ProjectRestController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping("/createProject")
    public ResponseEntity<ProjectDTO> createNewProject(@RequestBody NewProjectDTO newProjectDTO) {
    var userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (userDetails instanceof OrganisationAdministrator) {
            OrganisationAdministrator organisationAdministrator = (OrganisationAdministrator) userDetails;

            Project newProject = new Project(
                    newProjectDTO.name(),
                    newProjectDTO.description(),
                    LocalDateTime.now(),
                    newProjectDTO.deadline(),
                    ProjectStatus.ONGOING,
                    organisationAdministrator.getOrganization()
            );

            Project createdProject = projectService.createNewProject(newProject);

            // Convert the createdProject to a ProjectDTO (you need to implement this conversion)


            return ResponseEntity.status(HttpStatus.CREATED).body(new ProjectDTO(createdProject.getName(), createdProject.getDescription(), createdProject.getStartData(), createdProject.getDeadline(), createdProject.getProjectStatus()));
        } else {
            // Handle the case where the user is not an OrganisationAdministrator
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }


}
