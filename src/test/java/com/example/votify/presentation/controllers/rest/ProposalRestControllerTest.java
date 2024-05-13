package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.idea.ProposalStatus;
import com.example.votify.presentation.dtos.proposalsDTOs.CreateCommentRequestDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.CreateProposalRequestDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.UpdateProposalStatusRequestDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class ProposalRestControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    @WithUserDetails("orgAdmin")
    void getAllProposalsOfProjectOfProjectNotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/project/{projectId}", 10))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void getAllProposalsOfProjectOfEmptyProposalsList() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/project/{projectId}", 3))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void getAllProposalsOfProjectListWithElements() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/project/{projectId}", 1)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1));
    }

    //---------------------------

//    @Test
//    @WithUserDetails("orgAdmin")
//    void getProposalOfProjectNotExist() throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/{proposalId}/project/{projectId}", 1, 10)
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isNotFound());
//    }

//    @Test
//    @WithUserDetails("orgAdmin")
//    void getProposalNotExistOfProject() throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/{proposalId}/project/{projectId}", 10, 1)
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isNotFound());
//    }

//    @Test
//    @WithUserDetails("orgAdmin")
//
//    void getProposalOfProject() throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/{proposalId}/project/{projectId}", 3, 2)
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.id").value(3));
//    }

    // ------------------------------------------------
    @Test
    @WithUserDetails("orgAdmin")
    void addNewProposalWithProjectNotExists() throws Exception {

        CreateProposalRequestDTO requestDTO = new CreateProposalRequestDTO();
        requestDTO.setProjectId(10L);
        requestDTO.setEmail("margarita@email.com");
        requestDTO.setDescription("Test description!");
        mockMvc.perform(post("/api/proposals/")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void addNewProposalWithEmailNotProvided() throws Exception {

        CreateProposalRequestDTO requestDTO = new CreateProposalRequestDTO();
        requestDTO.setProjectId(10L);
        requestDTO.setEmail(null);
        requestDTO.setDescription("Test description!");
        mockMvc.perform(post("/api/proposals")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.email").exists());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void addNewProposalWithDescriptionNotProvided() throws Exception {

        CreateProposalRequestDTO requestDTO = new CreateProposalRequestDTO();
        requestDTO.setProjectId(10L);
        requestDTO.setEmail("haneen@email.com");
        requestDTO.setDescription("");
        mockMvc.perform(post("/api/proposals")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.description").exists());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void addNewProposalWithAllProvided() throws Exception {

        CreateProposalRequestDTO requestDTO = new CreateProposalRequestDTO();
        requestDTO.setProjectId(1L);
        requestDTO.setEmail("rania@email.com");
        requestDTO.setDescription("Test Description");
        mockMvc.perform(post("/api/proposals")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated()).andDo(result -> System.out.println(result.getResponse().getContentAsString()));
    }

    // ---------------------------------------------------------
    @Test
    @WithUserDetails("orgAdmin")
    void updateProposalStatusIdsConflict() throws Exception {

        UpdateProposalStatusRequestDTO requestDTO = new UpdateProposalStatusRequestDTO();
        requestDTO.setProposalId(2L);
        requestDTO.setProposalStatus(ProposalStatus.ACCEPTED.toString());
        mockMvc.perform(patch("/api/proposals/{proposalId}", 1)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isConflict());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void updateProposalStatusProposalNotExists() throws Exception {

        UpdateProposalStatusRequestDTO requestDTO = new UpdateProposalStatusRequestDTO();
        requestDTO.setProposalId(10L);
        requestDTO.setProposalStatus(ProposalStatus.ACCEPTED.toString());
        mockMvc.perform(patch("/api/proposals/{proposalId}", 10)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isNotFound());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void updateProposalStatusAllWellProvided() throws Exception {

        UpdateProposalStatusRequestDTO requestDTO = new UpdateProposalStatusRequestDTO();
        requestDTO.setProposalId(2L);
        requestDTO.setProposalStatus(ProposalStatus.ACCEPTED.toString());
        mockMvc.perform(patch("/api/proposals/{proposalId}", 2L)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andDo(result -> System.out.println("Update ProposalStatus Results: " + result.getResponse().getContentAsString()));
    }
//------------------------------------

    @Test
    @WithUserDetails("orgAdmin")
    void deleteProposalNotExists() throws Exception {

        mockMvc.perform(delete("/api/proposals/{proposalId}", 10)
                        .with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void deleteProposalExists() throws Exception {

        mockMvc.perform(delete("/api/proposals/{proposalId}", 1)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
    //-------------------------------

    @Test
    @WithUserDetails("orgAdmin")
    void getAllCommentsOfProposalNotExist() throws Exception {
        mockMvc.perform(get("/api/proposals/{proposalId}/comments", 10))
                .andExpect(status().isNotFound());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void getEmptyCommentsListOfProposal() throws Exception {
        mockMvc.perform(get("/api/proposals/{proposalId}/comments", 3))
                .andExpect(status().isNoContent());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void getAllCommentsListOfProposal() throws Exception {
        mockMvc.perform(get("/api/proposals/{proposalId}/comments", 2))
                .andExpect(status().isOk())
                .andDo(result -> System.out.println("Comments of  Proposals Results: " + result.getResponse().getContentAsString()));
    }


    //-------------------------

    @Test
    @WithUserDetails("orgAdmin")
    void addCommentToProposalNoEmail() throws Exception {
        CreateCommentRequestDTO requestDTO = new CreateCommentRequestDTO();
        requestDTO.setEmail(null);
        requestDTO.setCommentTxt("comment 1");
        mockMvc.perform(post("/api/proposals/{proposalId}/comments", 2)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO))
                        .with(csrf()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email").exists());

    }

    @Test
    @WithUserDetails("orgAdmin")
    void addCommentToProposalNoTxt() throws Exception {
        CreateCommentRequestDTO requestDTO = new CreateCommentRequestDTO();
        requestDTO.setEmail("sara@email.com");
        requestDTO.setCommentTxt("");
        mockMvc.perform(post("/api/proposals/{proposalId}/comments", 2)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO))
                        .with(csrf()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.commentTxt").exists());

    }

    @Test
    @WithUserDetails("orgAdmin")
    void addCommentToProposalNotExists() throws Exception {
        CreateCommentRequestDTO requestDTO = new CreateCommentRequestDTO();
        requestDTO.setEmail("sara@email.com");
        requestDTO.setCommentTxt("comment 1");
        mockMvc.perform(post("/api/proposals/{proposalId}/comments", 10)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO))
                        .with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void addCommentToProposal() throws Exception {
        CreateCommentRequestDTO requestDTO = new CreateCommentRequestDTO();
        requestDTO.setEmail("sara@email.com");
        requestDTO.setCommentTxt("comment 1");
        mockMvc.perform(post("/api/proposals/{proposalId}/comments", 3)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO))
                        .with(csrf()))
                .andExpect(status().isCreated())
                .andDo(result -> System.out.println("Adding comment results : " + result.getResponse().getContentAsString()));
    }

    //--------------------------------------
    @Test
    @WithUserDetails("orgAdmin")
    void deleteCommentNotExistOfProposal() throws Exception {
        mockMvc.perform(delete("/api/proposals/comments/{commentId}", 10)
                        .with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void deleteCommentExistOfProposal() throws Exception {
        mockMvc.perform(delete("/api/proposals/comments/{commentId}", 1)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

}
