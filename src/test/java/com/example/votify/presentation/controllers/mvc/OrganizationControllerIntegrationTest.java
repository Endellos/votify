package com.example.votify.presentation.controllers.mvc;

import com.example.votify.service.contracts.OrganizationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class OrganizationControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrganizationService organizationService;

    @Test
    @WithUserDetails(value = "platformAdmin")
    public void testOneOrg_ValidId_ReturnsOrganizationPage() throws Exception {


        mockMvc.perform(MockMvcRequestBuilders.get("/organization/all-organizations/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("organization/one-organization.html"));


    }
    @Test
    @WithUserDetails(value = "platformAdmin")
    public void testOneOrg_InvalidId_ReturnsErrorPage() throws Exception {



        mockMvc.perform(MockMvcRequestBuilders.get("/organization/all-organizations/999"))
                .andExpect(status().isOk())
                .andExpect(view().name("error"))
                .andExpect(model().attribute("errorCode", "404"))
                .andExpect(model().attribute("errorMessage", "Organization not found!"));
    }
}
