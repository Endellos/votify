package com.example.votify.presentation.controllers.rest;

import com.example.votify.domain.project.Statement;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.presentation.dtos.flowDTOs.StatementRequestDTO;
import com.example.votify.presentation.dtos.flowDTOs.StatementResponseDTO;
import com.example.votify.security.OrgAdminOnly;
import com.example.votify.service.contracts.FlowService;
import com.example.votify.service.contracts.StatementService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statement")
public class StatementRestController {

    private final StatementService statementService;
    private final FlowService flowService;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final ModelMapper modelMapper;

    public StatementRestController(StatementService statementService, FlowService flowService, ModelMapper modelMapper) {
        this.statementService = statementService;
        this.flowService = flowService;
        this.modelMapper = modelMapper;
    }




    @OrgAdminOnly
    @PostMapping("/{flowId}")
    public ResponseEntity<StatementResponseDTO> addFlowStatement(@AuthenticationPrincipal UserDetails userDetails,
                                                                 @RequestBody StatementRequestDTO requestDTO,
                                                                 @PathVariable("flowId") Long flowId) {
        if (userDetails == null) {
            logger.error("User details not found");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        logger.info("Access granted for user: " + userDetails.getUsername());
        logger.info("Attempting to add statement to flow ID: " + flowId);

        try {
            flowService.getFlowById(flowId);
            logger.info("Flow found");
            logger.info("Statement: " + requestDTO.getStatement());
        } catch (EntityNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }

        Statement statement = flowService.addNewStatement(flowId, requestDTO.getStatement());
        if (statement == null) {
            return ResponseEntity.notFound().build();
        }

        StatementResponseDTO responseDTO = modelMapper.map(statement, StatementResponseDTO.class);
        return ResponseEntity.ok(responseDTO);
    }



    @PatchMapping("/{flowId}")
    @OrgAdminOnly
    public ResponseEntity<StatementResponseDTO> patchStatement(@AuthenticationPrincipal UserDetails userDetails,
                                                               @RequestBody StatementRequestDTO requestDTO,
                                                               @PathVariable("statementId") Long statementId) {
        if (userDetails == null) {
            logger.error("User details not found");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        logger.info("Access granted for user: " + userDetails.getUsername());
        logger.info("Attempting to update statement ID: " + statementId + " with content: " + requestDTO.getStatement());

        try {
            Statement existingStatement = statementService.getStatementById(statementId);
            if (existingStatement == null) {
                logger.error("Statement not found");
                return ResponseEntity.notFound().build();
            }

            // Assuming there's a method in StatementService to update a statement
            Statement updatedStatement = statementService.updateStatement(statementId, requestDTO.getStatement());
            StatementResponseDTO responseDTO = modelMapper.map(updatedStatement, StatementResponseDTO.class);

            logger.info("Statement updated successfully");
            return ResponseEntity.ok(responseDTO);

        } catch (EntityNotFoundException e) {
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error("Error updating statement: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping("/{flowId}")
    public ResponseEntity<StatementResponseDTO> getStatementByFlowId(@PathVariable("flowId") Long flowId) {
        try {
            Statement statement = statementService.findStatementByFlowId(flowId);
            if (statement == null) {
                logger.info("No statement found for flow ID: " + flowId);
                return ResponseEntity.noContent().build();
            }
            StatementResponseDTO responseDTO = modelMapper.map(statement, StatementResponseDTO.class);
            logger.info("Statement retrieved successfully for flow ID: " + flowId);
            return ResponseEntity.ok(responseDTO);
        } catch (EntityNotFoundException e) {
            logger.error("Entity not found: " + e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            logger.error("Error retrieving statement: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
