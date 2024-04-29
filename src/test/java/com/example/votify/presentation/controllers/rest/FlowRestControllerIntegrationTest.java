//package com.example.votify.presentation.controllers.rest;
//import com.example.PostgresqlContainer;
//import com.example.votify.presentation.dtos.flowDTOs.NewFlowDTO;
//import com.example.votify.service.contracts.FlowService;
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
//
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class FlowRestControllerIntegrationTest {
//
//    @Container
//    @ServiceConnection
//    public static PostgreSQLContainer<PostgresqlContainer> postgres = PostgresqlContainer.getInstance();
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private FlowService flowService;
//
//
//    @Test
//    @WithUserDetails("orgAdmin")
//    public void testCreateNewFlow_Success() throws Exception {
//        // Prepare input data
//        int projectId = 1;
//        NewFlowDTO newFlowDTO = new NewFlowDTO("Subtheme Name", "LINEAR");
//        int flowCount = flowService.getAllFlows().size();
//
//        // Perform POST request to /projects/{projectId}/subthemes
//        ObjectMapper objectMapper = new ObjectMapper();
//        String requestBody = objectMapper.writeValueAsString(newFlowDTO);
//
//
////do the call and check if the status is created
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/{projectId}/flows", projectId)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(requestBody))
//                .andExpect(status().isCreated());
//
////        now check if the flow count has increased by 1
//        int newFlowCount = flowService.getAllFlows().size();
//        assertEquals(flowCount + 1, newFlowCount);
//
//
//
//
//    }
//
//    @Test
//    @WithUserDetails("orgAdmin")
//    public void testCreateNewFlow_404NonExistentProjectId() throws Exception {
//        // Prepare input data
//        //non existent project id
//        int projectId = 100;
//        NewFlowDTO newFlowDTO = new NewFlowDTO("Subtheme Name", "LINEAR");
//        int flowCount = flowService.getAllFlows().size();
//
//        // Perform POST request to /projects/{projectId}/subthemes
//        ObjectMapper objectMapper = new ObjectMapper();
//        String requestBody = objectMapper.writeValueAsString(newFlowDTO);
//
//
////do the call and check if the status is created
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/{projectId}/flows", projectId)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(requestBody))
//                .andExpect(status().isNotFound());
//
////        now check if the flow count has increased, here it should not have increased
//        int newFlowCount = flowService.getAllFlows().size();
//        assertEquals(flowCount , newFlowCount);
//
//
//
//
//    }
//
//    @Test
//    @Transactional
//    @WithUserDetails("orgAdmin")
//    public void testCreateNewFlow_404NonExistentSubtheme() throws Exception {
//        // Prepare input data
//
//        int projectId = 1;
////        non existent subtheme
//        NewFlowDTO newFlowDTO = new NewFlowDTO("I dont exist", "LINEAR");
//        int flowCount = flowService.getAllFlows().size();
//
//        // Perform POST request to /projects/{projectId}/subthemes
//        ObjectMapper objectMapper = new ObjectMapper();
//        String requestBody = objectMapper.writeValueAsString(newFlowDTO);
//
//
////do the call and check if the status is created
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/{projectId}/flows", projectId)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(requestBody))
//                .andExpect(status().isNotFound());
//
////        now check if the flow count has increased, here it should not have increased
//        int newFlowCount = flowService.getAllFlows().size();
//        assertEquals(flowCount , newFlowCount);
//
//
//
//
//    }
//}
