package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.answer.*;
import com.example.votify.presentation.dtos.answerDTOs.*;
import com.example.votify.service.contracts.AnswerService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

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

    @GetMapping("/{id}")
    public ResponseEntity<?> getAnswerById(@PathVariable Long id) {

        var answerList =  answerService.findAnswersByQuestionId(id);

        List<Object> answerDTOs = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();


        for (Answer answer : answerList) {
            Object dto = null;
            if (answer instanceof MultipleChoiceAnswer) {

                // Map MultipleChoiceAnswer to MultipleChoiceAnswerDTO
                MultipleChoiceAnswerDTO multipleChoiceAnswerDTO = modelMapper.map(answer, MultipleChoiceAnswerDTO.class);

                // Map List<Choice> to List<ChoiceDTO> for possibleChoices
                List<ChoiceDTO> choiceDTOs = modelMapper.map(((MultipleChoiceAnswer) answer).getSelectedChoices(), new TypeToken<List<ChoiceDTO>>() {
                }.getType());
                multipleChoiceAnswerDTO.setSelectedChoices(choiceDTOs);

                dto = multipleChoiceAnswerDTO;

            } else if (answer instanceof OpenAnswer) {
                // Map OpenAnswer to its corresponding DTO
                dto = modelMapper.map(answer, OpenAnswerDTO.class);
            } else if (answer instanceof ScaleAnswer) {
                // Map ScaleAnswer to its corresponding DTO
                dto = modelMapper.map(answer, ScaleAnswerDTO.class);
            } else if (answer instanceof SingleChoiceAnswer) {
                // Map SingleChoiceAnswer to SingleChoiceAnswerDTO
                SingleChoiceAnswerDTO singleChoiceAnswerDTO = modelMapper.map(answer, SingleChoiceAnswerDTO.class);

                // Map List<Choice> to List<ChoiceDTO> for possibleChoices
                if (((SingleChoiceAnswer) answer).getSelectedChoice() != null) {
                    ChoiceDTO choiceDTOs = modelMapper.map(((SingleChoiceAnswer) answer).getSelectedChoice(), new TypeToken<ChoiceDTO>() {}.getType());
                    singleChoiceAnswerDTO.setSelectedChoice(choiceDTOs);
                } else {
                    singleChoiceAnswerDTO.setSelectedChoice(null); // Or handle null choice case as needed
                }

                dto = singleChoiceAnswerDTO;
            } else if (answer instanceof YesNoAnswer) {
                dto = modelMapper.map(answer, YesNoAnswerDTO.class);
            }
            if (dto != null) {
                answerDTOs.add(dto);
            }
        }


        return ResponseEntity.ok(answerDTOs);


    }

}
