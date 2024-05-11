//package com.example.votify.presentation.controllers.rest;
//
//import com.example.votify.security.OrgAdminOnly;
//import com.example.votify.service.contracts.GoogleCloudStorageBucketRestService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import java.net.URL;
//import java.util.concurrent.CompletableFuture;
//
///**
// * Controller for managing file operations on Google Cloud Storage.
// * This includes uploading files, deleting files, and generating download URLs.
// */
//@RestController
//@RequestMapping("/api/gcs")
//public class GoogleCloudStorageBucketController {
//
//    private final GoogleCloudStorageBucketRestService googleCloudStorageBucketRestService;
//
//    /**
//     * Constructs a GoogleCloudStorageBucketController with the specified GoogleCloudStorageBucketServiceImpl.
//     *
//     * @param googleCloudStorageBucketRestService the service implementation used for interacting with Google Cloud Storage
//     */
//    @Autowired
//    public GoogleCloudStorageBucketController(GoogleCloudStorageBucketRestService googleCloudStorageBucketRestService) {
//        this.googleCloudStorageBucketRestService = googleCloudStorageBucketRestService;
//    }
//
//    /**
//     * Uploads a file to Google Cloud Storage and returns a CompletableFuture that will eventually contain the URL of the uploaded file.
//     *
//     * @param file the MultipartFile to upload
//     * @return a ResponseEntity with a CompletableFuture that, when completed, provides the string URL of the uploaded file
//     */
//    @PostMapping("/upload")
//    public ResponseEntity<CompletableFuture<String>> uploadFile(@RequestParam("file") MultipartFile file) {
//        CompletableFuture<String> uploadFuture = googleCloudStorageBucketRestService.uploadFile(file);
//        return ResponseEntity.ok(uploadFuture);
//    }
//
//    /**
//     * Deletes a specified file from Google Cloud Storage.
//     * This endpoint requires the caller to be an organization administrator.
//     *
//     * @param blobName the name of the blob to delete
//     * @return a ResponseEntity with a CompletableFuture that, when completed, will indicate whether the file was successfully deleted
//     */
//    @OrgAdminOnly
//    @DeleteMapping("/{blobName}")
//    public ResponseEntity<CompletableFuture<Boolean>> deleteFile(@PathVariable String blobName) {
//        CompletableFuture<Boolean> deleteFuture = googleCloudStorageBucketRestService.deleteFile(blobName);
//        return ResponseEntity.ok(deleteFuture);
//    }
//
//    /**
//     * Generates a temporary download URL for a file stored in Google Cloud Storage.
//     * The URL is valid for 5 minutes.
//     *
//     * @param blobName the name of the blob for which to generate the download URL
//     * @return a ResponseEntity containing the temporary download URL as a string
//     */
//    @GetMapping("/{blobName}")
//    public ResponseEntity<String> generateDownloadUrl(@PathVariable String blobName) {
//        URL signedUrl = googleCloudStorageBucketRestService.generateSignedUrl(blobName, 5);
//        return ResponseEntity.ok(signedUrl.toString());
//    }
//}
