package com.example.votify.presenation.controllers.rest;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.ProjectStatus;
import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.domain.user.Organization;
import com.example.votify.presentation.controllers.rest.ProjectRestController;
import com.example.votify.presentation.dtos.NewProjectDTO;
import com.example.votify.security.CustomUserDetails;
import com.example.votify.service.ProjectService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@RunWith(SpringRunner.class)
@WebMvcTest(ProjectRestController.class)
// Update the controller class reference
public class ProjectRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProjectService projectService;

    @Test
    public void testCreateProject() throws Exception {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        // Mock the UserDetails and SecurityContextHolder
        Organization organization = new Organization(1L, "Test Organization", "Test Description");
      var orgAdmin=  new OrganisationAdministrator("bob", "mob",LocalDateTime.now(), "orgAdmin", "password", true, organization);
        CustomUserDetails userDetails = new CustomUserDetails("orgAdmin", "password", new ArrayList<>(), 1L);
        Authentication authentication = mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(userDetails);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Mock the projectService.createProject method
        when(projectService.createProject(any())).thenReturn(createSampleProject());

        // Create a NewProjectDTO for testing
        NewProjectDTO newProjectDTO = new NewProjectDTO("Test Project", "Test Description", LocalDateTime.now());


        // Perform the POST request
        mockMvc.perform(post("/api/projects/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newProjectDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Project"))
                .andExpect(jsonPath("$.description").value("Test Description"));

        // Optionally, you can add more assertions based on the expected behavior of your method.
    }

    private Project createSampleProject() {
        // Implement logic to create a sample Project for testing
        return new Project("Sample Project", "Sample Description", LocalDateTime.now(), LocalDateTime.now().plusDays(7), ProjectStatus.ONGOING, new Organization(1L, "Test Organization", "Test Description"));
    }
}
