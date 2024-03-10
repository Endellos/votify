package com.example.votify.presenation.controllers.rest;


import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.ProjectStatus;
import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.domain.user.Organization;
import com.example.votify.presentation.controllers.rest.ProjectRestController;
import com.example.votify.presentation.dtos.projectDTOs.NewProjectDTO;
import com.example.votify.security.CustomUserDetails;
import com.example.votify.service.UserService;

import com.example.votify.service.contracts.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import static org.mockito.Mockito.when;

@WebMvcTest(ProjectRestController.class)
@AutoConfigureMockMvc
@ExtendWith(MockitoExtension.class)
public class ProjectControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private ProjectService projectService;

    @Mock
    private UserService userService;

    @InjectMocks
    private ProjectRestController projectController;


    public Collection<? extends GrantedAuthority> getAuthoritiesForOrgAdmin() {
        // Create a SimpleGrantedAuthority for the ORG_ADMIN role
        GrantedAuthority orgAdminAuthority = new SimpleGrantedAuthority("ROLE_ORG_ADMIN");

        // Create a collection with the authority
        Collection<? extends GrantedAuthority> authorities = Collections.singletonList(orgAdminAuthority);

        return authorities;
    }
    @Test
    @WithMockUser(username = "orgAdmin", roles = {"ORG_ADMIN"})
    public void testCreateProject() throws Exception {
        // Mocked user details
        CustomUserDetails userDetails = new CustomUserDetails("orgAdmin", "password", getAuthoritiesForOrgAdmin(), 2L );

        // Mocked organization administrator
        Organization orgAdminOrganization = new Organization();
        when(userService.getOrganisationAdministratorByUserName("orgAdmin")).thenReturn(new OrganisationAdministrator("bob","mob", LocalDateTime.now(),"orgAdmin", "password", false,orgAdminOrganization));

        // Mocked new project DTO
        NewProjectDTO newProjectDTO = new NewProjectDTO("Test Project", "Test Project Description", LocalDateTime.now().plusDays(7));

        // Mocked project creation
        Project createdProject = new Project("Test Project", "Test Project Description", LocalDateTime.now(), LocalDateTime.now().plusDays(7), ProjectStatus.ONGOING, orgAdminOrganization);
        when(projectService.createNewProject(Mockito.any())).thenReturn(createdProject);

        // Perform the HTTP request
        mockMvc.perform(MockMvcRequestBuilders
                .post("/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(newProjectDTO.toString())  // Using toString() of the record
                .with(SecurityMockMvcRequestPostProcessors.user(userDetails)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Test Project"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.description").value("Test Project Description"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.deadline").value("2024-03-17T12:00:00"));

        // Verify that the service method was called with the correct arguments
        Mockito.verify(projectService, Mockito.times(1)).createNewProject(Mockito.any());
    }
}
