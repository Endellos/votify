package com.example.votify.presentation.controllers.rest;
import com.example.votify.service.contracts.ExportService;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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



    @GetMapping("/download/{fileName}")
    public ResponseEntity<InputStreamResource> downloadFile(@PathVariable String fileName) throws IOException {
        Path filePath = Paths.get("/", fileName);
        ByteArrayInputStream bis = new ByteArrayInputStream(Files.readAllBytes(filePath));

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName);
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE);

        return ResponseEntity.ok()
                .headers(headers)
                .body(new InputStreamResource(bis));
    }
}