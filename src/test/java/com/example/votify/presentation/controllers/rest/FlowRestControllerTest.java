package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.project.Flow;
import com.example.votify.persistance.SubthemeRepository;
import com.example.votify.presentation.dtos.flowDTOs.ChangeStateFlowDTO;
import com.example.votify.presentation.dtos.flowDTOs.NewFlowDTO;
import com.example.votify.service.contracts.FlowService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FlowRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FlowService flowService;

    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    SubthemeRepository subthemeRepository;
    private Long flowId;

    @BeforeEach
    void setUp(){
        Flow flow = new Flow();
        flow.setSubtheme(subthemeRepository.findById(1L).orElse(null));
        flowId = flowService.saveFlow(flow).getId();
    }


    @Test
    @WithUserDetails("orgAdmin")
    public void testCreateNewFlow_Success() throws Exception {
        // Prepare input data
        int projectId = 1;
        NewFlowDTO newFlowDTO = new NewFlowDTO("Subtheme Name 1", "LINEAR", "FLow Name");
        int flowCount = flowService.getAllFlows().size();

        // Perform POST request to /projects/{projectId}/subthemes
        String requestBody = objectMapper.writeValueAsString(newFlowDTO);


//do the call and check if the status is created
        mockMvc.perform(MockMvcRequestBuilders.post("/api/{projectId}/flows", projectId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(requestBody))
                .andExpect(status().isCreated());

//        now check if the flow count has increased by 1
        int newFlowCount = flowService.getAllFlows().size();
        assertEquals(flowCount + 1, newFlowCount);


    }

    @Test
    @WithUserDetails("orgAdmin")
    public void testCreateNewFlow_404NonExistentProjectId() throws Exception {
        // Prepare input data
        //non existent project id
        int projectId = 100;
        NewFlowDTO newFlowDTO = new NewFlowDTO("Subtheme Name", "LINEAR", "Flow Name");
        int flowCount = flowService.getAllFlows().size();

        // Perform POST request to /projects/{projectId}/subthemes
        String requestBody = objectMapper.writeValueAsString(newFlowDTO);


//do the call and check if the status is created
        mockMvc.perform(MockMvcRequestBuilders.post("/api/{projectId}/flows", projectId)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNotFound());

//        now check if the flow count has increased, here it should not have increased
        int newFlowCount = flowService.getAllFlows().size();
        assertEquals(flowCount, newFlowCount);


    }

    @Test
    @Transactional
    @WithUserDetails("orgAdmin")
    public void testCreateNewFlow_404NonExistentSubtheme() throws Exception {
        // Prepare input data

        int projectId = 1;
//        non existent subtheme
        NewFlowDTO newFlowDTO = new NewFlowDTO("I dont exist", "LINEAR", "Flow Name");
        int flowCount = flowService.getAllFlows().size();

        // Perform POST request to /projects/{projectId}/subthemes
        String requestBody = objectMapper.writeValueAsString(newFlowDTO);


//do the call and check if the status is created
        mockMvc.perform(MockMvcRequestBuilders.post("/api/{projectId}/flows", projectId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(requestBody))
                .andExpect(status().isNotFound());

//        now check if the flow count has increased, here it should not have increased
        int newFlowCount = flowService.getAllFlows().size();
        assertEquals(flowCount, newFlowCount);


    }

    @Test
    @WithUserDetails("orgAdmin")
    void disableAFlowSuccess() throws Exception {

        ChangeStateFlowDTO requestDto = new ChangeStateFlowDTO(flowId, false);

        String requestBody = objectMapper.writeValueAsString(requestDto);
        mockMvc.perform(patch("/api/{projectId}/flows", 1)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNoContent());

    }

    @Test
    @WithUserDetails("orgAdmin")
    void disableAFlowNotExists() throws Exception {

        ChangeStateFlowDTO requestDto = new ChangeStateFlowDTO(100L, false);

        String requestBody = objectMapper.writeValueAsString(requestDto);
        mockMvc.perform(patch("/api/{projectId}/flows", 1)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNotFound());

    }

    @Test
    @WithUserDetails("orgAdmin")
    void disableAFlowProjectNotFound() throws Exception {

        ChangeStateFlowDTO requestDto = new ChangeStateFlowDTO(100L, false);

        String requestBody = objectMapper.writeValueAsString(requestDto);
        mockMvc.perform(patch("/api/{projectId}/flows", 100)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNotFound());

    }



    @Test
    @WithUserDetails("orgAdmin")
    void enableAFlowSuccess() throws Exception {
        ChangeStateFlowDTO requestDto = new ChangeStateFlowDTO(flowId, true);

        String requestBody = objectMapper.writeValueAsString(requestDto);
        mockMvc.perform(patch("/api/{projectId}/flows", 1)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNoContent());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void enableAFlowNotExists() throws Exception {
        ChangeStateFlowDTO requestDto = new ChangeStateFlowDTO(100L, true);

        String requestBody = objectMapper.writeValueAsString(requestDto);
        mockMvc.perform(patch("/api/{projectId}/flows", 1)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNotFound());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void enableAFlowProjectNotExists() throws Exception {
        ChangeStateFlowDTO requestDto = new ChangeStateFlowDTO(1L, true);

        String requestBody = objectMapper.writeValueAsString(requestDto);
        mockMvc.perform(patch("/api/{projectId}/flows", 100)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNotFound());
    }

}
