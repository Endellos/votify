package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.question.Question;
import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.domain.user.UserRole;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.presentation.dtos.questionDTOs.UpdateQuestionDTO;
import com.example.votify.service.contracts.QuestionService;
import com.example.votify.service.contracts.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/{flowId}/questions")
public class QuestionRestController {
    private final QuestionService questionService;
    private final UserService userService;


    @Autowired
    public QuestionRestController(QuestionService questionService, UserService userService) {
        this.questionService = questionService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Void> createSingleQuestion(@RequestBody @Valid NewQuestionDTO newQuestionDTO, @PathVariable("flowId") Long flowId) {

        Question question = questionService.addNewQuestion(newQuestionDTO, flowId);

        if (question == null) {
            return ResponseEntity.internalServerError().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {

        questionService.deleteQuestionById(id);

        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> updateQuestion(@RequestBody @Valid UpdateQuestionDTO updateQuestionDTO, @PathVariable Long id) {

        if (!updateQuestionDTO.getId().equals(id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        Question question = questionService.getQuestionById(id);
        if (question == null) {
            return ResponseEntity.notFound().build();
        }

        questionService.updateQuestion(updateQuestionDTO);
        return ResponseEntity.noContent().build();

    }

}