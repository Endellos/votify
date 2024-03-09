package com.example.votify.presenation.controllers.rest;

import com.example.votify.domain.project.ProjectStatus;
import com.example.votify.presentation.controllers.rest.ProjectRestController;
import com.example.votify.presentation.dtos.NewProjectDTO;
import com.example.votify.service.ProjectService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProjectRestController.class)
// Update the controller class reference
public class ProjectRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProjectService projectService;

    @InjectMocks
    private ProjectRestController projectRestController; // Update the injected controller reference

    @Autowired
    private ObjectMapper objectMapper;

    // Additional setup if needed

    @Test
    @WithUserDetails("orgAdmin")
    public void testCreateProject() throws Exception {
        NewProjectDTO newProjectDTO = new NewProjectDTO("Test Project", "Test Description", LocalDateTime.now(), ProjectStatus.ONGOING);


        // Perform the request and assert the response
        mockMvc.perform(post("/createProject")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newProjectDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Project"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.deadline").exists()); // Add more assertions as needed
    }
}
