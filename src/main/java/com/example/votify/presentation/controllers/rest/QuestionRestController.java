package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.question.*;

import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.presentation.dtos.questionDTOs.*;
import com.example.votify.service.UserService;
import com.example.votify.service.contracts.QuestionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.modelmapper.ModelMapper;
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

    private final ModelMapper modelMapper;

    @Autowired
    public QuestionRestController(QuestionService questionService, UserService userService, ModelMapper modelMapper) {
        this.questionService = questionService;
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @PostMapping("/single")
    public ResponseEntity<SingleChoiceQuestionDTO> createSingleQuestion(@RequestBody @Valid SingleChoiceQuestionDTO singleChoiceQuestionDTO,
                                                                        @AuthenticationPrincipal UserDetails userDetails) {
        if (isOrgAdmin(userDetails)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Question question = modelMapper.map(singleChoiceQuestionDTO, SingleChoiceQuestion.class);
        SingleChoiceQuestionDTO responseDTO = modelMapper.map(questionService.createQuestion(question), SingleChoiceQuestionDTO.class);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PostMapping("/multiple")
    public ResponseEntity<MultipleChoiceQuestionDTO> createMultipleChoiceQuestion(@RequestBody @Valid MultipleChoiceQuestionDTO multipleChoiceQuestion,
                                                                                  @AuthenticationPrincipal UserDetails userDetails) {
        if (isOrgAdmin(userDetails)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Question question = modelMapper.map(multipleChoiceQuestion, MultipleChoiceQuestion.class);
        MultipleChoiceQuestionDTO responseDTO = modelMapper.map(questionService.createQuestion(question), MultipleChoiceQuestionDTO.class);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }


    @PostMapping("/open")
    public ResponseEntity<OpenQuestionDTO> createOpenQuestion(@RequestBody @Valid OpenQuestionDTO openQuestionDTO,
                                                              @AuthenticationPrincipal UserDetails userDetails) {
        if (isOrgAdmin(userDetails)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Question question = modelMapper.map(openQuestionDTO, OpenQuestion.class);
        OpenQuestionDTO responseDTO = modelMapper.map(questionService.createQuestion(question), OpenQuestionDTO.class);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }


    @PostMapping("/scale")
    public ResponseEntity<ScaleQuestionDTO> createScaleQuestion(@RequestBody @Valid ScaleQuestionDTO scaleQuestionDTO,
                                                                @AuthenticationPrincipal UserDetails userDetails) {
        if (isOrgAdmin(userDetails)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Question question = modelMapper.map(scaleQuestionDTO, ScaleQuestion.class);
        ScaleQuestionDTO responseDTO = modelMapper.map(questionService.createQuestion(question), ScaleQuestionDTO.class);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PostMapping("/yesno")
    public ResponseEntity<YesNoQuestionDTO> createYesNoQuestion(@RequestBody @Valid YesNoQuestionDTO yesNoQuestionDTO,
                                                                @AuthenticationPrincipal UserDetails userDetails) {
        if (isOrgAdmin(userDetails)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Question question = modelMapper.map(yesNoQuestionDTO, YesNoQuestion.class);
        YesNoQuestionDTO responseDTO = modelMapper.map(questionService.createQuestion(question), YesNoQuestionDTO.class);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    private boolean isOrgAdmin(UserDetails userDetails) {

        return userService.getOrganisationAdministratorByUserName(userDetails.getUsername()) != null;
    }
}
