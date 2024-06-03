package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.domain.question.Question;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.SubthemeRepository;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.service.contracts.QuestionService;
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
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class QuestionRestControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private QuestionService questionService;
    @Autowired
    private SubthemeRepository subthemeRepository;
    @Autowired
    private FlowRepository flowRepository;
    private Long flowId;

    @BeforeEach
    void setup(){
        Flow flow = new Flow();
        flow.setSubtheme(subthemeRepository.findById(1L).orElse(null));


        flowId = flowRepository.save(flow).getId();
    }

    @Test
    @WithUserDetails("orgAdmin")
    public void testCreateSingleQuestion_Success() throws Exception {

        int questionCount = questionService.getAllQuestions().size();

        // Prepare input data
        NewQuestionDTO newQuestionDTO = new NewQuestionDTO();
        newQuestionDTO.setQuestionContent("Sample question content");
        newQuestionDTO.setQuestionType("YES_NO");
        newQuestionDTO.setPossibleAnswerChoices(Collections.emptyList());

        // Perform POST request
        mockMvc.perform(MockMvcRequestBuilders.post("/api/{flowId}/questions", flowId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(new ObjectMapper().writeValueAsString(newQuestionDTO)))
                .andExpect(MockMvcResultMatchers.status().isCreated());

//        now check if the question count has increased by 1
        int newQuestionCount = questionService.getAllQuestions().size();
        assertEquals(questionCount + 1, newQuestionCount);
    }

    @Test
    @WithUserDetails("orgAdmin")
    public void testCreateSingleQuestion_NonExistentFlow() throws Exception {

        int flowId = 100;

        int questionCount = questionService.getAllQuestions().size();

        // Prepare input data
        NewQuestionDTO newQuestionDTO = new NewQuestionDTO();
        newQuestionDTO.setQuestionContent("Sample question content");
        newQuestionDTO.setQuestionType("YES_NO");
        newQuestionDTO.setPossibleAnswerChoices(Collections.emptyList());

        // Perform POST request
        mockMvc.perform(MockMvcRequestBuilders.post("/api/{flowId}/questions", flowId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(new ObjectMapper().writeValueAsString(newQuestionDTO)))
                .andExpect(MockMvcResultMatchers.status().isNotFound());

//        now check if the question count has increased: it should not have increased
        int newQuestionCount = questionService.getAllQuestions().size();
        assertEquals(questionCount, newQuestionCount);
    }


    @Test

    @WithUserDetails("orgAdmin")
    public void testCreateSingleQuestion_WrongRequest() throws Exception {
        int questionCount = questionService.getAllQuestions().size();

        // Prepare input data
        NewQuestionDTO newQuestionDTO = new NewQuestionDTO();
        newQuestionDTO.setQuestionContent("Sample question content");
        newQuestionDTO.setQuestionType("wrongType");
        newQuestionDTO.setPossibleAnswerChoices(Collections.emptyList());

        // Perform POST request
        mockMvc.perform(MockMvcRequestBuilders.post("/api/{flowId}/questions", flowId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                        .content(new ObjectMapper().writeValueAsString(newQuestionDTO)))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());

//        now check if the question count has increased: it should not have increased
        int newQuestionCount = questionService.getAllQuestions().size();
        assertEquals(questionCount, newQuestionCount);
    }

}
