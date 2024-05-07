package com.example.votify.presentation.controllers.rest;

import com.example.votify.presentation.dtos.answerDTOs.NewMultipleChoiceAnswerDTO;
import com.example.votify.presentation.dtos.answerDTOs.NewOpenAnswerDTO;
import com.example.votify.presentation.dtos.answerDTOs.NewSingleChoiceAnswerDTO;
import com.example.votify.presentation.dtos.answerDTOs.NewYesNoAnswerDTO;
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
    public ResponseEntity<String> createMultipleChoiceAnswer(@RequestBody NewMultipleChoiceAnswerDTO newDto) {
        try {
            answerService.createMultipleChoiceAnswer(newDto);
            return ResponseEntity.ok("Multiple choice answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }


    @PostMapping("/create/single-choice")
    public ResponseEntity<String> createSingleChoiceAnswer(@RequestBody NewSingleChoiceAnswerDTO newDto) {
        try {
            answerService.createSingleChoiceAnswer(newDto);
            return ResponseEntity.ok("Single choice answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

    @PostMapping("/create/open")
    public ResponseEntity<String> createSingleChoiceAnswer(@RequestBody NewOpenAnswerDTO newDto) {
        try {
            answerService.createOpenAnswer(newDto);
            return ResponseEntity.ok("Open answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

    @PostMapping("/create/yesno")
    public ResponseEntity<String> createYesNoChoiceAnswer(@RequestBody NewYesNoAnswerDTO newDto) {
        try {
            answerService.createYesNoAnswer(newDto);
            return ResponseEntity.ok("Open answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

}
