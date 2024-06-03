package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.domain.question.Question;
import com.example.votify.persistance.*;
import com.example.votify.presentation.dtos.answerDTOs.NewMultipleChoiceAnswerDTO;
import com.example.votify.service.contracts.AnswerService;
import com.example.votify.service.contracts.QuestionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AnswerRestControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AnswerService answerService;

    @Autowired
    private QuestionService questionService;
    @Autowired
    private SubthemeRepository subthemeRepository;
    @Autowired
    private FlowRepository flowRepository;

    @Autowired
    private QuestionRepository questionRepository;
    private Long questionId;
    @Autowired
    private ChoiceRepository choiceRepository;
    @Autowired
    private AnswerRepository answerRepository;
    private Long choiceId;

    @BeforeEach
    void setup(){
        Flow flow = new Flow();
        flow.setSubtheme(subthemeRepository.findById(1L).orElse(null));

        Question multipleChoiceQuestion = new MultipleChoiceQuestion();
        multipleChoiceQuestion.setQuestionContent("Question content");
        multipleChoiceQuestion.setFlow(flow);

        Choice choice = new Choice();
        choice.setValue("Choice content");
        choice.setQuestion(multipleChoiceQuestion);

        flowRepository.save(flow);
        questionId = questionRepository.save(multipleChoiceQuestion).getId();
        choiceId = choiceRepository.save(choice).getId();
    }

    @Test
    @WithUserDetails("orgAdmin")
    void testCreateMultipleChoiceAnswer() throws Exception {
        // Prepare data
        NewMultipleChoiceAnswerDTO newDto = new NewMultipleChoiceAnswerDTO();
        newDto.setQuestionId(questionId);
        newDto.setSelectedChoicesIds(Collections.singletonList(choiceId)); // Assuming choice IDs are Longs

        // Perform the request
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.post("/api/answers/create/multiple-choice")
                .contentType(MediaType.APPLICATION_JSON)
                        .with(csrf())
                .content(objectMapper.writeValueAsString(newDto)))
                .andReturn();

        // Assertions
        assertEquals(200, mvcResult.getResponse().getStatus());




        var answers = answerService.getAllAnswer();

        var answersForQuestion = questionService.getAnswersForQuestionId(1L);

        assertFalse(answers.isEmpty(), "Answers should not be empty");
        assertFalse(answersForQuestion.isEmpty(), "Answers should not be empty");

    }

    @AfterEach
    void cleanup(){
        questionRepository.deleteAll();
        choiceRepository.deleteAll();
        flowRepository.deleteAll();
    }

}
