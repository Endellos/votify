package com.example.presentation.controllers.mvc;

import com.example.votify.domain.project.Project;
import com.example.votify.service.contracts.ProjectService;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;


import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProjectControllerIntegrationTest {

//    private static final Logger logger = LoggerFactory.getLogger(ProjectControllerIntegrationTest.class);

    @Autowired
    private MockMvc mockMvc;



    @Autowired
    private ProjectService projectService;

    @Test
    @Transactional
    @WithUserDetails("orgAdmin") // Assuming this user exists in your database
    public void testCreateProject() throws Exception {
        // Prepare input data
        String projectName = "Test Project";
        String projectDescription = "Test description";
        LocalDate deadline = LocalDate.now().plusDays(7); // Set a deadline 7 days from now

        String requestBody = "name=" + projectName +
                "&description=" + projectDescription +
                "&deadline=" + deadline.toString();
        // Perform POST request to /create
        mockMvc.perform(MockMvcRequestBuilders.post("/projects/create")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .content(requestBody))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/projects"));

        // Optionally, you can assert the project creation in the database
        Project createdProject = projectService.getProjectByName(projectName);
        assertNotNull(createdProject);
        assertEquals(projectDescription, createdProject.getDescription());
        assertEquals(deadline, createdProject.getDeadline());
    }


}
