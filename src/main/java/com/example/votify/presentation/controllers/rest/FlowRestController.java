package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.domain.question.Question;
import com.example.votify.exceptions.EntityNotFoundException;

import com.example.votify.exceptions.FlowNotFoundException;
import com.example.votify.presentation.dtos.flowDTOs.*;

import com.example.votify.service.contracts.*;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/{projectId}/flows")
public class FlowRestController {
    private final FlowService flowService;

    private final ProjectService projectService;

    private final ModelMapper modelMapper;

    private final MultipleChoiceQuestionService multipleChoiceQuestionService;
    private final OpenQuestionService openQuestionService;
    private final ScaleQuestionService scaleQuestionService;
    private final SingleChoiceQuestionService singleChoiceQuestionService;
    private final YesNoQuestionService yesNoQuestionService;

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    public FlowRestController(FlowService flowService,
                              ProjectService projectService,
                              ModelMapper modelMapper,
                              MultipleChoiceQuestionService multipleChoiceQuestionService,
                              ScaleQuestionService scaleQuestionService,
                              OpenQuestionService openQuestionService,
                              SingleChoiceQuestionService singleChoiceQuestionService,
                              YesNoQuestionService yesNoQuestionService) {
        this.flowService = flowService;
        this.projectService = projectService;
        this.modelMapper = modelMapper;
        this.multipleChoiceQuestionService = multipleChoiceQuestionService;
        this.scaleQuestionService = scaleQuestionService;
        this.openQuestionService = openQuestionService;
        this.singleChoiceQuestionService = singleChoiceQuestionService;
        this.yesNoQuestionService = yesNoQuestionService;
    }

    @GetMapping("/{flowId}")
    public ResponseEntity<FlowResponseDTO> getFlow(@PathVariable("flowId") Long flowId) {

        // I return the flow by id
        try {
            Flow flow = flowService.getFlowById(flowId);
            // Here after i check everything, I return the flow to the facilitator with a response OK
            FlowResponseDTO responseDTO = modelMapper.map(flow, FlowResponseDTO.class);
            return ResponseEntity.ok(responseDTO);
        } catch (EntityNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }

    }


    @PatchMapping
    public ResponseEntity<Void> toggleFlowState(@RequestBody ChangeStateFlowDTO changeStateFlowDTO,
                                                @PathVariable("projectId") Long projectId) {

        try {

            projectService.getProjectById(projectId);
            flowService.pauseOrResumeFlow(changeStateFlowDTO.flowId(), changeStateFlowDTO.isActive());
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }

    }


    @PostMapping
    public ResponseEntity<FlowResponseDTO> createNewFlow(@RequestBody NewFlowDTO newFlowDTO, @PathVariable("projectId") Long projectId) {

        try {

            Flow flow = flowService.createNewFlow(newFlowDTO, projectId);
            FlowResponseDTO responseDTO = modelMapper.map(flow, FlowResponseDTO.class);
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

        } catch (EntityNotFoundException e) {
            logger.error("EntityNotFoundException: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            logger.error("General Exception: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }


    }


    // get a list of all flows from the database
    @GetMapping("/all")
    public ResponseEntity<List<FlowResponseDTO>> getAllFlows() {

        List<Flow> flows = flowService.getAllFlows();
        List<FlowResponseDTO> responseDTO = flows.stream().map(flow -> modelMapper.map(flow, FlowResponseDTO.class)).toList();
        return ResponseEntity.ok(responseDTO);
    }

    //delete a flow from the database
    @DeleteMapping("/{flowId}")
    public ResponseEntity<Void> deleteFlowById(@PathVariable("flowId") Long flowId) {

        try {
            flowService.getFlowById(flowId);

        } catch (EntityNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
        flowService.deleteFlow(flowId);
        return ResponseEntity.noContent().build();
    }
}
