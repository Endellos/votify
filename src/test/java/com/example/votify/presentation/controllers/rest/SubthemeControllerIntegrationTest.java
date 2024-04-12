package com.example.votify.presentation.controllers.rest;


import com.example.votify.domain.project.Subtheme;
import com.example.votify.presentation.dtos.subthemeDTOs.AddSubthemeDTO;
import com.example.votify.service.contracts.SubthemeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SubthemeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SubthemeService subthemeService;

    @Test
    @Transactional
    @WithUserDetails("orgAdmin")
    public void testCreateSubtheme_Success() throws Exception {
        // Prepare input data
        int projectId = 1;
        String subthemeName = "Test Subtheme";
        String subthemeDescription = "Test description";
        AddSubthemeDTO addSubthemeDTO = new AddSubthemeDTO(subthemeName, subthemeDescription);


        // Perform POST request to /projects/{projectId}/subthemes
        ObjectMapper objectMapper = new ObjectMapper();
        String requestBody = objectMapper.writeValueAsString(addSubthemeDTO);


        mockMvc.perform(MockMvcRequestBuilders.post("/api/"+projectId+"/subtheme")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated());


        Subtheme subtheme = subthemeService.getByNameAndProjectId(subthemeName, projectId);
        assertNotNull(subtheme);
        assertEquals(subthemeDescription, subtheme.getDescription());

    }


    @Test
    @Transactional
    @WithUserDetails("orgAdmin")
    public void testCreateSubtheme_404() throws Exception {
        // Prepare input data
//        give it non existent project id
        int projectId = 100;
        String subthemeName = "Test Subtheme";
        String subthemeDescription = "Test description";
        AddSubthemeDTO addSubthemeDTO = new AddSubthemeDTO(subthemeName, subthemeDescription);


        // Perform POST request to /projects/{projectId}/subthemes
        ObjectMapper objectMapper = new ObjectMapper();
        String requestBody = objectMapper.writeValueAsString(addSubthemeDTO);


        mockMvc.perform(MockMvcRequestBuilders.post("/api/"+projectId+"/subtheme")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                //expect 404
                .andExpect(status().isNotFound());


        Subtheme subtheme = subthemeService.getByNameAndProjectId(subthemeName, projectId);
        //subtheme is not created
        assertNull(subtheme);


    }


}
