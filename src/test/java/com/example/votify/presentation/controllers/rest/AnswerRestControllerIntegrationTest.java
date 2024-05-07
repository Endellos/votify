package com.example.votify.presentation.controllers.rest;

import com.example.votify.presentation.dtos.answerDTOs.NewMultipleChoiceAnswerDTO;
import com.example.votify.service.contracts.AnswerService;
import com.example.votify.service.contracts.QuestionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class AnswerRestControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AnswerService answerService;

    @Autowired
    private QuestionService questionService;

    @Test
    @WithUserDetails("orgAdmin")
    void testCreateMultipleChoiceAnswer() throws Exception {
        // Prepare data
        NewMultipleChoiceAnswerDTO newDto = new NewMultipleChoiceAnswerDTO();
        newDto.setQuestionId(1L);
        newDto.setSelectedChoicesIds(Collections.singletonList(1L)); // Assuming choice IDs are Longs

        // Perform the request
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post("/api/answers/create/multiple-choice")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newDto)))
                .andReturn();

        // Assertions
        assertEquals(200, mvcResult.getResponse().getStatus());




        var ansers = answerService.getAllAnswer();

        var answersforQuestion = questionService.getAnswersForQuestionId(1L);

        assertFalse(ansers.isEmpty(), "Answers should not be empty");
        assertFalse(answersforQuestion.isEmpty(), "Answers should not be empty");

    }

}
