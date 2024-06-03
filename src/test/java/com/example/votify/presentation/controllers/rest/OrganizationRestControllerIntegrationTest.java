package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.user.Organization;
import com.example.votify.persistance.OrganizationRepository;
import com.example.votify.service.contracts.OrganizationService;
import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class OrganizationRestControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrganizationRepository organizationRepository;

    @Test
    @WithUserDetails("platformAdmin")
    public void testDeleteOrganization_ValidId_ReturnsNoContent() throws Exception {
//        Set up
        Organization organization = new Organization();
        organization.setName("Test Organization");
        organization.setDescription("Test Description");
        var org = organizationRepository.save(organization);

        Long orgId = org.getId();

        mockMvc.perform(delete("/api/organizations/" + orgId) .with(csrf()))
                .andExpect(status().isNoContent());

        // Verify that the organization is deleted from the repository
        assertFalse(organizationRepository.existsById(orgId));
    }

    @Test
    @WithUserDetails("platformAdmin")
    public void testDeleteOrganization_InvalidId_ReturnsNotFound() throws Exception {

        int orgCountBefore= (int) organizationRepository.count();
        Long orgId = Long.MAX_VALUE; // Assuming an invalid organization ID

        mockMvc.perform(delete("/api/organizations/" + orgId) .with(csrf()))
                .andExpect(status().isNotFound());


        int orgCountAfter= (int) organizationRepository.count();
        // Verify that no organization is deleted from the repository
        assertEquals(orgCountBefore,orgCountAfter);
    }
}
