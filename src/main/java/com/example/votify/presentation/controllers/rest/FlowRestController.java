package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Statement;
import com.example.votify.exceptions.FlowNotFoundException;
import com.example.votify.exceptions.SubthemeNotFoundException;
import com.example.votify.presentation.dtos.flowDTOs.FlowResponseDTO;

import com.example.votify.presentation.dtos.flowDTOs.NewFlowDTO;
import com.example.votify.presentation.dtos.flowDTOs.NewStatementRequestDTO;
import com.example.votify.presentation.dtos.flowDTOs.StatementResponseDTO;
import com.example.votify.service.contracts.FlowService;
import com.example.votify.service.contracts.UserService;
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

    private final ModelMapper modelMapper;

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    public FlowRestController(FlowService flowService, ModelMapper modelMapper) {
        this.flowService = flowService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/{flowId}")
    public ResponseEntity<FlowResponseDTO> getFlow(@PathVariable("flowId") Long flowId) {


        // I return the flow by id
        try {
            Flow flow = flowService.getFlowById(flowId);
            // Here after i check everything, I return the flow to the facilitator with a response OK
            FlowResponseDTO responseDTO = modelMapper.map(flow, FlowResponseDTO.class);
            return ResponseEntity.ok(responseDTO);
        }catch (FlowNotFoundException e){
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();}
        catch (Exception e){
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }





    }


    @PatchMapping("/{flowId}")
    public ResponseEntity<Void> toggleFlowState(@RequestParam(name = "active", defaultValue = "true") boolean active,
                                                @PathVariable("flowId") Long flowId) {


        // I return the flow by id
        try {
            Flow flow = flowService.getFlowById(flowId);
            // Here after i check everything, I return the flow to the facilitator with a response OK
            FlowResponseDTO responseDTO = modelMapper.map(flow, FlowResponseDTO.class);
            // Here I update the flow state either pause or resume the flow base on
            // the param passed "active" and then I return a response NoContent which means success
            boolean updated = flowService.pauseOrResumeFlow(flowId, active);
            if (updated) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.internalServerError().build();
            }

        }catch (FlowNotFoundException e){
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();}
        catch (Exception e){
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }

    }

    @PostMapping("/{flowId}/statement")
    public ResponseEntity<StatementResponseDTO> addFlowStatement(@RequestBody NewStatementRequestDTO requestDTO,
                                                                 @PathVariable("flowId") Long flowId) {


        try {
         flowService.getFlowById(flowId);
            // Here after i check everything, I return the flow to the facilitator with a response OK
        }catch (FlowNotFoundException e){
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();}
        catch (Exception e){
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
        // Here I add a new statement and connect it to the Flow
        Statement statement = flowService.addNewStatement(flowId, requestDTO.getStatement(), requestDTO.getStaticVisual(), requestDTO.getDynamicVisual());
        if (statement == null) {
            return ResponseEntity.internalServerError().build();
        }

        StatementResponseDTO responseDTO = modelMapper.map(statement, StatementResponseDTO.class);

        // Here  I return a response ok with a body of new statement data.
        return ResponseEntity.ok(responseDTO);

    }

    @PostMapping
    public ResponseEntity<FlowResponseDTO> createNewFlow(@RequestBody NewFlowDTO newFlowDTO, @PathVariable("projectId") int projectId) {

        try {
            Flow flow = flowService.createNewFlow(newFlowDTO, projectId);
            FlowResponseDTO responseDTO = modelMapper.map(flow, FlowResponseDTO.class);
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
        } catch (SubthemeNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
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
    @DeleteMapping("/delete/{flowId}")
    public ResponseEntity<Void> deleteFlowById(@PathVariable("flowId") Long flowId) {

        try {
           flowService.getFlowById(flowId);

        }catch (FlowNotFoundException e){
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();}
        catch (Exception e){
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
        flowService.deleteFlow(flowId);
        return ResponseEntity.noContent().build();
    }
}
