package com.example.votify.presentation.controllers.rest;
import com.example.votify.presentation.dtos.flowDTOs.QuestionAnswersDTO;
import com.example.votify.service.contracts.ExportService;
import com.example.votify.service.contracts.FlowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/flow/export")
public class ExportRestController {

    private final ExportService exportService;

    public ExportRestController(ExportService exportService) {
        this.exportService = exportService;
    }

    @GetMapping("/{flowId}")
    public ResponseEntity<?> exportFlow(@PathVariable Long flowId) {
        try {
            exportService.export(flowId);
            return ResponseEntity.ok().body(Map.of("message", "Export successful"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", e.getMessage()));
        }
    }
}