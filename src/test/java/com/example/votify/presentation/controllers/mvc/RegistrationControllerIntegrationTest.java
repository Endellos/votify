//package com.example.votify.presentation.controllers.mvc;
//
//import com.example.PostgresqlContainer;
//
//import com.example.votify.service.contracts.UserService;
//
//import org.junit.jupiter.api.Test;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithUserDetails;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//import org.springframework.web.servlet.ModelAndView;
//import org.testcontainers.containers.PostgreSQLContainer;
//import org.testcontainers.junit.jupiter.Container;
//import org.testcontainers.junit.jupiter.Testcontainers;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@Testcontainers
//public class RegistrationControllerIntegrationTest {
//    @Container
//    @ServiceConnection
//    public static PostgreSQLContainer<PostgresqlContainer> postgres = PostgresqlContainer.getInstance();
//
//
//    private static final Logger logger = LoggerFactory.getLogger(ProjectControllerIntegrationTest.class);
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private UserService userService;
//
//    @Test
//    @WithUserDetails("orgAdmin") // Assuming this user exists in your database
//    public void registerFacilitator_Successes() throws Exception {
//
//        String firstName = "John";
//        String lastName = "Doe";
//        String email = "johndoe@example.com";
//
//        // Perform POST request to /register
//        mockMvc.perform(MockMvcRequestBuilders.post("/register/facilitator")
//                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
//                        .param("firstName", firstName)
//                        .param("lastName", lastName)
//                        .param("email", email))
//                .andExpect(MockMvcResultMatchers.status().is3xxRedirection());
//
//        var user = userService.getUserByUserName(email);
//        assertNotNull(user);
//        assertEquals(email, user.getUsername());
//        assertEquals(firstName, user.getFirstName());
//        assertEquals(lastName, user.getLastName());
//        assertNull(user.getPassword());
//
//    }
//
//
//    @Test
//    @WithUserDetails("orgAdmin") // Assuming this user exists in your database
//    public void registerFacilitator_Error() throws Exception {
//
//        String firstName = "";
//        String lastName = "Doe";
//        String email = "johndoe@example.com";
//
//        // Perform POST request to /register
//        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/register/facilitator")
//                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
//                        .param("firstName", firstName)
//                        .param("lastName", lastName)
//                        .param("email", email))
//                .andExpect(MockMvcResultMatchers.status().is2xxSuccessful()).andReturn();
//
//        ModelAndView mav = result.getModelAndView();
//        assertNotNull(mav);
//        assertTrue(mav.getModelMap().containsAttribute("error"));
//
//
//        var user = userService.getUserByUserName(email);
//        assertNull(user);
//
//
//    }
//
//}
