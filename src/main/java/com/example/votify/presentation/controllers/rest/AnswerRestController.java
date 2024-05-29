package com.example.votify.presentation.controllers.rest;

import com.example.votify.presentation.dtos.answerDTOs.*;
import com.example.votify.service.contracts.AnswerService;
import com.example.votify.service.impl.AnswerServiceImpl;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/answers")
public class AnswerRestController {

    private final AnswerService answerService;
    private Logger logger = LoggerFactory.getLogger(AnswerRestController.class);

    public AnswerRestController(AnswerService answerService) {
        this.answerService = answerService;
    }


    @PostMapping("/create/multiple-choice")
    public ResponseEntity<String> createMultipleChoiceAnswer(@RequestBody @Valid NewMultipleChoiceAnswerDTO newDto) {
        try {
           logger.info("Received DTO: " + newDto.getSelectedChoicesIds());
            answerService.createMultipleChoiceAnswer(newDto);
            return ResponseEntity.ok("Multiple choice answer created successfully!");
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



    @PostMapping("/create/single-choice")
    public ResponseEntity<String> createSingleChoiceAnswer(@RequestBody @Valid NewSingleChoiceAnswerDTO newDto) {
        try {
            answerService.createSingleChoiceAnswer(newDto);
            return ResponseEntity.ok("Single choice answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

    @PostMapping("/create/open")
    public ResponseEntity<String> createOpenAnswer(@RequestBody @Valid NewOpenAnswerDTO newDto) {
        try {
            answerService.createOpenAnswer(newDto);
            return ResponseEntity.ok("Open answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

    @PostMapping("/create/yesno")
    public ResponseEntity<String> createYesNoChoiceAnswer(@RequestBody @Valid NewYesNoAnswerDTO newDto) {
        try {
            answerService.createYesNoAnswer(newDto);
            return ResponseEntity.ok("Yes No answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

    @PostMapping("/create/scale")
    public ResponseEntity<String> createScaleAnswer(@RequestBody @Valid NewScaleAnswerDTO newDto) {
        try {
            answerService.createScaleAnswer(newDto);
            return ResponseEntity.ok("Scale answer created successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

    @PostMapping("/skip/{id}")
    public ResponseEntity<String> skipAnswer(@PathVariable Long id) {
        try {
            answerService.skipQuestion(id);
            return ResponseEntity.ok("Answer skipped successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body( e.getMessage());
        }
    }

}
