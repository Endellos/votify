package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.idea.Proposal;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.persistance.ProposalRepository;
import com.example.votify.persistance.SubthemeRepository;
import com.example.votify.presentation.dtos.proposalsDTOs.CreateCommentRequestDTO;
import com.example.votify.presentation.dtos.proposalsDTOs.CreateProposalRequestDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.util.FileCopyUtils;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.io.IOException;
import java.util.List;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ProposalRestControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private SubthemeRepository subthemeRepository;
    private Long subthemeWithProposalsId;
    private Long subthemeWithoutProposalsId;

    @BeforeEach
    void setUp(){
        List<Subtheme> subthemes = subthemeRepository.findAll();
        subthemeWithProposalsId = subthemes.get(0).getId();
        subthemeWithoutProposalsId = subthemes.get(1).getId();
        Proposal proposal = new Proposal();
    }


    @Test
    @WithUserDetails("orgAdmin")
    void getAllProposalsOfSubthemeOfSubthemeNotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/subtheme/{subthemeId}", 10) .with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void getAllProposalsOfSubthemeOfEmptyProposalsList() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/subtheme/{subthemeId}", subthemeWithoutProposalsId) .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void getAllProposalsOfSubthemeListWithElements() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/subtheme/{subthemeId}", subthemeWithProposalsId)
                        .with(csrf())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1));
    }

    //---------------------------

    @Test
    @WithUserDetails("orgAdmin")
    void getProposalOfSubthemeNotExist() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/{proposalId}",10)
                        .with(csrf())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails("orgAdmin")
    void getProposalNotExistOfSubtheme() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/proposals/{proposalId}", 1)
                        .with(csrf())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    // ------------------------------------------------
    @Test
    @WithUserDetails("orgAdmin")
    void addNewProposalWithSubthemeNotExists() throws Exception {

        CreateProposalRequestDTO requestDTO = new CreateProposalRequestDTO();
        requestDTO.setSubthemeId(10L);
        requestDTO.setEmail("margarita@email.com");
        requestDTO.setDescription("Test description!");
        mockMvc.perform(post("/api/proposals/")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isNotFound());
    }

//    @Test
//    @WithUserDetails("orgAdmin")
//    void addNewProposalWithEmailNotProvided() throws Exception {
//
//        MockMultipartFile image = getImageAsMultipartFile("static/assets/all-subthemes-back.png");
//        mockMvc.perform(multipart("/api/proposals")
//                        .file(image)
//                        .param("subthemeId", "1")
//                        .param("email", "")
//                        .param("description", "I would like to suggests.....")
//                        .contentType(MediaType.MULTIPART_FORM_DATA)
//                        .accept(MediaType.APPLICATION_JSON)
//                        .with(csrf()))
//                .andExpect(status().isBadRequest()).
//                andDo(result -> System.out.println(result.getResponse().getContentAsString()));
//    }

//    @Test
//    @WithUserDetails("orgAdmin")
//    void addNewProposalWithDescriptionNotProvided() throws Exception {
//
//        MockMultipartFile image = getImageAsMultipartFile("static/assets/all-subthemes-back.png");
//        mockMvc.perform(multipart("/api/proposals")
//                        .file(image)
//                        .param("subthemeId", "1")
//                        .param("email", "haneen@email.com")
//                        .param("description", "")
//                        .contentType(MediaType.MULTIPART_FORM_DATA)
//                        .accept(MediaType.APPLICATION_JSON)
//                        .with(csrf()))
//                .andExpect(status().isBadRequest()).
//                andDo(result -> System.out.println(result.getResponse().getContentAsString()));
//    }


//    @Test
//    @WithUserDetails("orgAdmin")
//    void addNewProposalWithContentModerationPassed() throws Exception {
//
//        MockMultipartFile image = getImageAsMultipartFile("static/assets/all-subthemes-back.png");
//        mockMvc.perform(multipart("/api/proposals")
//                        .file(image)
//                        .param("subthemeId", "1")
//                        .param("email", "haneen@email.com")
//                        .param("description", "I would like to suggests.....")
//                        .contentType(MediaType.MULTIPART_FORM_DATA)
//                        .accept(MediaType.APPLICATION_JSON)
//                        .with(csrf()))
//                .andExpect(status().isCreated()).
//                andDo(result -> System.out.println("Response: "+result.getResponse().getContentAsString()));
//    }


//    @Test
//    @WithUserDetails("orgAdmin")
//    void addNewProposalWithContentModerationFailed() throws Exception {
//
//        MockMultipartFile image = getImageAsMultipartFile("static/assets/all-subthemes-back.png");
//        mockMvc.perform(multipart("/api/proposals")
//                        .file(image)
//                        .param("subthemeId", "1")
//                        .param("email", "haneen@email.com")
//                        .param("description", "shut the fuck up or I'll beat you")
//                        .contentType(MediaType.MULTIPART_FORM_DATA)
//                        .accept(MediaType.APPLICATION_JSON)
//                        .with(csrf()))
//                .andExpect(status().isNotAcceptable());
//    }


    public static MockMultipartFile getImageAsMultipartFile(String path) throws IOException {
        // Load the resource
        ClassPathResource resource = new ClassPathResource(path);

        // Convert resource to byte array
        byte[] content = FileCopyUtils.copyToByteArray(resource.getInputStream());

        // Create a MockMultipartFile object
        return new MockMultipartFile("image", resource.getFilename(), "image/png", content);
    }

    // ---------------------------------------------------------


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
        mockMvc.perform(get("/api/proposals/{proposalId}/comments", 10)
                        .with(csrf()))
                .andExpect(status().isNotFound());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void getEmptyCommentsListOfProposal() throws Exception {
        mockMvc.perform(get("/api/proposals/{proposalId}/comments", 3)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }


    @Test
    @WithUserDetails("orgAdmin")
    void getAllCommentsListOfProposal() throws Exception {
        mockMvc.perform(get("/api/proposals/{proposalId}/comments", 2)
                        .with(csrf()))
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
