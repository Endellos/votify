package com.example.votify.presentation.controllers.rest;

import com.example.votify.presentation.dtos.answerDTOs.NewMultipleChoiceAnswerDTO;
import com.example.votify.service.contracts.AnswerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/answers")
public class AnswerRestController {

    private final AnswerService answerService;

    public AnswerRestController(AnswerService answerService) {
        this.answerService = answerService;
    }


    @PostMapping("/create/multiple-choice")
    public ResponseEntity<Void> createMultipleChoiceAnswer(@RequestBody NewMultipleChoiceAnswerDTO newDto){
        answerService.createMultipleChoiceAnswer(newDto);

        return ResponseEntity.ok().build();





    }
}
