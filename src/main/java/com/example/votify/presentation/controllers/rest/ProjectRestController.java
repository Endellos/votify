//package com.example.votify.presentation.controllers.rest;
//import com.example.votify.domain.project.Project;
//import com.example.votify.domain.project.ProjectStatus;
//import com.example.votify.presentation.dtos.projectDTOs.NewProjectDTO;
//import com.example.votify.security.CustomUserDetails;
//import com.example.votify.service.UserService;
//import com.example.votify.service.contracts.ProjectService;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import java.time.LocalDateTime;
//
//@RestController
//@RequestMapping("/api/projects")
//public class ProjectRestController {
//
//
//    private final ProjectService projectService;
//
//    private final UserService userService;
//
//    public ProjectRestController(ProjectService projectService, UserService userService) {
//        this.projectService = projectService;
//        this.userService = userService;
//    }
//
//    @PostMapping("/create")
//    public ResponseEntity<com.example.votify.presentation.dtos.ProjectDTOs.ProjectDTO>
//    createProject(@RequestBody NewProjectDTO newProjectDTO,
//                  @AuthenticationPrincipal CustomUserDetails userDetails) {
//
//
////        find the user by the username
//        var orgAdmin = userService.getOrganisationAdministratorByUserName(userDetails.getUsername());
//
//        if (orgAdmin != null) {
//
//            Project newProject = new Project(
//                    newProjectDTO.name(),
//                    newProjectDTO.description(),
//                    LocalDateTime.now(),
//                    newProjectDTO.deadline(),
//                    ProjectStatus.ONGOING,
//                    orgAdmin.getOrganization()
//            );
//
//            Project createdProject = projectService.createNewProject(newProject);
//
//            // Convert the createdProject to a ProjectDTO (you need to implement this conversion)
//
//
//            return ResponseEntity.status(HttpStatus.CREATED).body(new com.example.votify.presentation.dtos.ProjectDTOs.ProjectDTO(createdProject.getName(), createdProject.getDescription(), createdProject.getStartData(), createdProject.getDeadline(), createdProject.getProjectStatus()));
//        } else {
//            // Handle the case where the user is not an OrganisationAdministrator
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
//        }
//    }
//
//
//}
