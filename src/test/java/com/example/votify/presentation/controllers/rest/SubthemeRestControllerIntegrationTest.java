//package com.example.votify.presentation.controllers.rest;
//
//
//import com.example.PostgresqlContainer;
//import com.example.votify.domain.project.Subtheme;
//import com.example.votify.presentation.dtos.subthemeDTOs.AddSubthemeDTO;
//import com.example.votify.service.contracts.SubthemeService;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithUserDetails;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.transaction.annotation.Transactional;
//import org.testcontainers.containers.PostgreSQLContainer;
//import org.testcontainers.junit.jupiter.Container;
//import org.testcontainers.junit.jupiter.Testcontainers;
//
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@Testcontainers
//public class SubthemeRestControllerIntegrationTest {
//
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private SubthemeService subthemeService;
//
//    @Test
//    @WithUserDetails("orgAdmin")
//    public void testCreateSubtheme_Success() throws Exception {
//        // Prepare input data
//        int projectId = 1;
//        String subthemeName = "Test Subtheme";
//        String subthemeDescription = "Test description";
//        AddSubthemeDTO addSubthemeDTO = new AddSubthemeDTO(subthemeName, subthemeDescription);
//
//
//        // Perform POST request to /projects/{projectId}/subthemes
//        ObjectMapper objectMapper = new ObjectMapper();
//        String requestBody = objectMapper.writeValueAsString(addSubthemeDTO);
//
//
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/"+projectId+"/subtheme")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(requestBody))
//                .andExpect(status().isCreated());
//
//
//        Subtheme subtheme = subthemeService.getByNameAndProjectId(subthemeName, projectId);
//        assertNotNull(subtheme);
//        assertEquals(subthemeDescription, subtheme.getDescription());
//
//    }
//
//
//    @Test
//    @WithUserDetails("orgAdmin")
//    public void testCreateSubtheme_404() throws Exception {
//        // Prepare input data
////        give it non existent project id
//        int projectId = 100;
//        String subthemeName = "Test Subtheme";
//        String subthemeDescription = "Test description";
//        AddSubthemeDTO addSubthemeDTO = new AddSubthemeDTO(subthemeName, subthemeDescription);
//
//
//        // Perform POST request to /projects/{projectId}/subthemes
//        ObjectMapper objectMapper = new ObjectMapper();
//        String requestBody = objectMapper.writeValueAsString(addSubthemeDTO);
//
//
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/"+projectId+"/subtheme")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(requestBody))
////                 expect 400
////               The HTTP status code 400 Bad Request indicates that the server cannot process the request due to a client error.
////               The request contains invalid or improper data.
//                .andExpect(status().isBadRequest());
//
//
//        Subtheme subtheme = subthemeService.getByNameAndProjectId(subthemeName, projectId);
//        //subtheme is not created
//        assertNull(subtheme);
//
//
//    }
//
//
//}
