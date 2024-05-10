//package com.example.votify.presentation.controllers.rest;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.test.context.support.WithUserDetails;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@WithUserDetails
//class FlowRestControllerTest {
//
//
//    @Autowired
//    private MockMvc mvc;
//
//
//    @Test
//    @WithUserDetails("facilitator")
//    void disableAFlow() throws Exception {
//        mvc.perform(patch("/api/{projectId}/flows/{flowId}?enable={value}", 1, 1, false)
//                        .with(csrf()))
//                .andExpect(status().isNoContent());
//
//    }
//
//
//    @Test
//    @WithUserDetails("facilitator")
//    void enableAFlow() throws Exception {
//        mvc.perform(patch("/api/{projectId}/flows/{flowId}?enable={value}", 1, 1, true)
//                        .with(csrf()))
//                .andExpect(status().isNoContent());
//
//    }
//
//    @Test
//    @WithUserDetails("facilitator")
//    void pauseAFlow() throws Exception {
//        mvc.perform(patch("/api/{projectId}/flows/{flowId}?pause={value}", 1, 1, true)
//                        .with(csrf()))
//                .andExpect(status().isNoContent());
//
//    }
//
//
//    @Test
//    @WithUserDetails("facilitator")
//    void resumeAFlow() throws Exception {
//
//        mvc.perform(patch("/api/{projectId}/flows/{flowId}?pause={value}", 1, 1, false)
//                        .with(csrf()))
//                .andExpect(status().isNoContent());
//    }
//}