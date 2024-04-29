package com.example.votify.presentation.controllers.rest;
import com.example.votify.service.impl.GcpStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.net.URL;

@RestController
@RequestMapping("/api/gcs")
public class GCSController {

    private final GcpStorageService gcs;

    @Autowired
    public GCSController(GcpStorageService GCS) {
        this.gcs = GCS;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String blobName = gcs.uploadFile(file);
            return ResponseEntity.ok("File uploaded successfully: " + blobName);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Upload failed: " + e.getMessage());
        }
    }

    @DeleteMapping("/{blobName}")
    public ResponseEntity<String> deleteFile(@PathVariable String blobName) {
        boolean deleted = gcs.deleteFile(blobName);
        if (deleted) {
            return ResponseEntity.ok("File deleted successfully.");
        } else {
            return ResponseEntity.internalServerError().body("Failed to delete the file.");
        }
    }


    @GetMapping("/{blobName}")
    public ResponseEntity<String> generateDownloadUrl(@PathVariable String blobName) {
        URL signedUrl = gcs.generateSignedUrl(blobName, 5); // URL valid for 5 minutes
        return ResponseEntity.ok(signedUrl.toString());
    }
}
