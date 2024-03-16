package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.question.Question;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.presentation.dtos.questionDTOs.SingleChoiceQuestionDTO;
import com.example.votify.service.UserService;
import com.example.votify.service.contracts.QuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/questions")
public class QuestionRestController {
    private final QuestionService questionService;
    private final UserService userService;


    @Autowired
    public QuestionRestController(QuestionService questionService, UserService userService) {
        this.questionService = questionService;
        this.userService = userService;
    }

    @PostMapping("/")
    public ResponseEntity<SingleChoiceQuestionDTO> createSingleQuestion(@RequestBody @Valid NewQuestionDTO newQuestionDTO,
                                                                        @AuthenticationPrincipal UserDetails userDetails) {
        if (isOrgAdmin(userDetails)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Question question = questionService.addNewQuestion(newQuestionDTO);

        if ( question == null) {
            return ResponseEntity.internalServerError().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    private boolean isOrgAdmin(UserDetails userDetails) {

        return userService.getOrganisationAdministratorByUserName(userDetails.getUsername()) != null;
    }
}