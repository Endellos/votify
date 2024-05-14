package com.example.votify.presentation.controllers.rest;
import com.example.votify.presentation.dtos.flowDTOs.QuestionAnswersDTO;
import com.example.votify.service.contracts.ExportService;
import com.example.votify.service.contracts.FlowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flow/export")
public class ExportRestController {

    private final ExportService exportService;

    public ExportRestController(ExportService exportService) {
        this.exportService = exportService;
    }

    @GetMapping("/{flowId}")
    public ResponseEntity<QuestionAnswersDTO> exportFlow(@PathVariable Long flowId) {
        exportService.export(flowId);
        return ResponseEntity.ok().build();
    }
}
