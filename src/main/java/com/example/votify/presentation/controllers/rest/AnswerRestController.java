package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.answer.MultipleChoiceAnswer;
import com.example.votify.presentation.dtos.answerDTOs.NewMultipleChoiceAnswer;
import com.example.votify.service.contracts.AnswerService;
import com.example.votify.service.contracts.ChoiceService;
import com.example.votify.service.contracts.QuestionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/answers")
public class AnswerRestController {

    private final AnswerService answerService;
    private final QuestionService questionService;

    private final ChoiceService choiceService;

    public AnswerRestController(AnswerService answerService, QuestionService questionService, ChoiceService choiceService) {
        this.answerService = answerService;
        this.questionService = questionService;
        this.choiceService = choiceService;
    }

    @PostMapping("/create/multiple-choice")
    public void createMultipleChoiceAnswer(@RequestBody NewMultipleChoiceAnswer newMultipleChoiceAnswer){
        MultipleChoiceAnswer multipleChoiceAnswer = new MultipleChoiceAnswer();
        multipleChoiceAnswer.setAnswerDateTime(LocalDateTime.now());
        multipleChoiceAnswer.setSkipped(false);

        newMultipleChoiceAnswer


    }
}
