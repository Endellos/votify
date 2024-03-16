package com.example.votify.presentation.controllers.rest;
import com.example.votify.domain.question.Question;


import com.example.votify.presentation.dtos.answerDTOs.NewAnswerDTO;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.service.contracts.QuestionService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/questions")
public class QuestionRestController {
    private final QuestionService questionService;
    private final ModelMapper modelMapper;

    @Autowired
    public QuestionRestController(QuestionService questionService, ModelMapper modelMapper) {
        this.questionService = questionService;
        this.modelMapper = modelMapper;
    }


    @PostMapping("/createQuestion")
    public ResponseEntity<NewAnswerDTO> createQuestion(@RequestBody @Valid NewQuestionDTO newQuestionDTO) {
        Question questionEntity = modelMapper.map(newQuestionDTO, Question.class);
        questionService.createQuestion(questionEntity);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}