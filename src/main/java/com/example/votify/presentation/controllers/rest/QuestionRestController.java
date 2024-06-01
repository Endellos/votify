package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.*;
import com.example.votify.presentation.dtos.questionDTOs.*;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.exceptions.QuestionCreationException;
import com.example.votify.presentation.dtos.answerDTOs.ChoiceDTO;
import com.example.votify.service.contracts.FlowService;
import com.example.votify.service.contracts.QuestionService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class QuestionRestController {
    private final QuestionService questionService;

    private final FlowService flowService;

    Logger logger = LoggerFactory.getLogger(this.getClass());


    @Autowired
    public QuestionRestController(QuestionService questionService, FlowService flowService) {
        this.questionService = questionService;
        this.flowService = flowService;
    }

    @GetMapping("/{flowId}/questions")
    public ResponseEntity<?> getAllQuestionsForFlow(@PathVariable("flowId") Long flowId) {

        var questionList = questionService.getQuestionsPerFlowId(flowId);
        List<Object> questionDTOs = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();


        for (Question question : questionList) {
            Object dto = null;
            if (question instanceof MultipleChoiceQuestion) {

                // Map MultipleChoiceQuestion to MultipleChoiceQuestionDTO
                MultipleChoiceQuestionDTO multipleChoiceQuestionDTO = modelMapper.map(question, MultipleChoiceQuestionDTO.class);

                // Map List<Choice> to List<ChoiceDTO> for possibleChoices
                List<ChoiceDTO> choiceDTOs = modelMapper.map(((MultipleChoiceQuestion) question).getPossibleChoices(), new TypeToken<List<ChoiceDTO>>() {
                }.getType());
                multipleChoiceQuestionDTO.setPossibleChoices(choiceDTOs);

                dto = multipleChoiceQuestionDTO;

            } else if (question instanceof OpenQuestion) {
                // Map OpenQuestion to its corresponding DTO
                dto = modelMapper.map(question, OpenQuestionDTO.class);
            } else if (question instanceof ScaleQuestion) {
                // Map ScaleQuestion to its corresponding DTO
                dto = modelMapper.map(question, ScaleQuestionDTO.class);
            } else if (question instanceof SingleChoiceQuestion) {
                // Map SingleChoiceQuestion to SingleChoiceQuestionDTO
                SingleChoiceQuestionDTO singleChoiceQuestionDTO = modelMapper.map(question, SingleChoiceQuestionDTO.class);

                // Map List<Choice> to List<ChoiceDTO> for possibleChoices
                List<ChoiceDTO> choiceDTOs = modelMapper.map(((SingleChoiceQuestion) question).getPossibleChoices(), new TypeToken<List<ChoiceDTO>>() {
                }.getType());
                singleChoiceQuestionDTO.setPossibleChoices(choiceDTOs);

                dto = singleChoiceQuestionDTO;
            } else if (question instanceof YesNoQuestion) {
                dto = modelMapper.map(question, YesNoQuestionDTO.class);
            }
            if (dto != null) {
                questionDTOs.add(dto);
            }
        }


        return ResponseEntity.ok(questionDTOs);


    }


    @PostMapping("/{flowId}/questions")
    public ResponseEntity<Void> createSingleQuestion(@RequestBody @Valid NewQuestionDTO newQuestionDTO, @PathVariable("flowId") Long flowId) {

        // Check if the flow exists
        try {
            flowService.getFlowById(flowId);
        } catch (EntityNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();
        }

        // Create the question
        try {
            questionService.addNewQuestion(newQuestionDTO, flowId);
        } catch (QuestionCreationException e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }


        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @DeleteMapping("/{flowId}/questions/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {

        questionService.deleteQuestionById(id);

        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{flowId}/questions/{id}")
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


    @GetMapping("questions/{questionId}")
    public ResponseEntity<?> getQuestionById(@PathVariable("questionId") Long questionId) {
        Question question = questionService.getQuestionById(questionId);
        ModelMapper modelMapper = new ModelMapper();
        Object dto = null;

        if (question instanceof MultipleChoiceQuestion) {

            // Map MultipleChoiceQuestion to MultipleChoiceQuestionDTO
            MultipleChoiceQuestionDTO multipleChoiceQuestionDTO = modelMapper.map(question, MultipleChoiceQuestionDTO.class);

            // Map List<Choice> to List<ChoiceDTO> for possibleChoices
            List<ChoiceDTO> choiceDTOs = modelMapper.map(((MultipleChoiceQuestion) question).getPossibleChoices(), new TypeToken<List<ChoiceDTO>>() {
            }.getType());
            multipleChoiceQuestionDTO.setPossibleChoices(choiceDTOs);

            dto = multipleChoiceQuestionDTO;

        } else if (question instanceof OpenQuestion) {
            // Map OpenQuestion to its corresponding DTO
            dto = modelMapper.map(question, OpenQuestionDTO.class);
        } else if (question instanceof ScaleQuestion) {
            // Map ScaleQuestion to its corresponding DTO
            dto = modelMapper.map(question, ScaleQuestionDTO.class);
        } else if (question instanceof SingleChoiceQuestion) {
            // Map SingleChoiceQuestion to SingleChoiceQuestionDTO
            SingleChoiceQuestionDTO singleChoiceQuestionDTO = modelMapper.map(question, SingleChoiceQuestionDTO.class);

            // Map List<Choice> to List<ChoiceDTO> for possibleChoices
            List<ChoiceDTO> choiceDTOs = modelMapper.map(((SingleChoiceQuestion) question).getPossibleChoices(), new TypeToken<List<ChoiceDTO>>() {
            }.getType());
            singleChoiceQuestionDTO.setPossibleChoices(choiceDTOs);

            dto = singleChoiceQuestionDTO;
        } else if (question instanceof YesNoQuestion) {
            dto = modelMapper.map(question, YesNoQuestionDTO.class);
        }
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }

    }
}
