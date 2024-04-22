package com.example.votify.presentation.controllers.rest;
import com.example.votify.service.impl.GcpStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.net.URL;

@RestController
@RequestMapping("/gcs")
public class GCSController {

    private final GcpStorageService gcpStorageService;

    @Autowired
    public GCSController(GcpStorageService gcpStorageService) {
        this.gcpStorageService = gcpStorageService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String blobName = gcpStorageService.uploadFile(file);
            return ResponseEntity.ok("File uploaded successfully: " + blobName);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/download/{blobName}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String blobName) {
        try {
            byte[] content = gcpStorageService.downloadFile(blobName);
            return ResponseEntity.ok(content);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    @DeleteMapping("/delete/{blobName}")
    public ResponseEntity<String> deleteFile(@PathVariable String blobName) {
        boolean deleted = gcpStorageService.deleteFile(blobName);
        if (deleted) {
            return ResponseEntity.ok("File deleted successfully.");
        } else {
            return ResponseEntity.internalServerError().body("Failed to delete the file.");
        }
    }

    @GetMapping("/download-url/{blobName}")
    public ResponseEntity<String> generateDownloadUrl(@PathVariable String blobName) {
        URL signedUrl = gcpStorageService.generateSignedUrl(blobName, 15); // URL valid for 15 minutes
        return ResponseEntity.ok(signedUrl.toString());
    }
}
