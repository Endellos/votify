package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.session.Installation;
import com.example.votify.exceptions.InstallationNotFoundException;
import com.example.votify.persistance.InstallationRepository;
import com.example.votify.service.contracts.InstallationFlowService;
import com.example.votify.service.contracts.InstallationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class InstallationRestControllerIntegrationTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private InstallationService installationService;


    @Autowired
    private ObjectMapper objectMapper;

    private Long installationId;
    @Autowired
    private InstallationRepository installationRepository;

    @BeforeEach
    void setup() {
        installationId = installationRepository.findAll().get(0).getId();
    }

    @Test
    @WithUserDetails(value = "orgAdmin")
    void shouldDeleteInstallationById() throws Exception {
        final var request = delete("/api/installation/{id}", installationId);

        mockMvc.perform(request.with(csrf()))
                .andExpect(status().isNoContent());

        assertThrows(InstallationNotFoundException.class, () -> {
            installationService.getFlowsByInstallationId(installationId);
        });
    }

    @Test
    void shouldNotAllowToDeleteInstallation() throws Exception {
        final var request = delete("/api/installation/{id}", installationId);

        mockMvc.perform(request .with(csrf()))
                .andExpect(status().isUnauthorized());
    }

}
