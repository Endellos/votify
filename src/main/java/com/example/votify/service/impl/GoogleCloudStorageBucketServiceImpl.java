package com.example.votify.service.impl;

import com.example.votify.service.contracts.GoogleCloudStorageBucketService;
import com.google.cloud.storage.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URL;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * Service implementation for handling file operations with Google Cloud Storage.
 * This class provides asynchronous methods to upload and delete files in a specified Google Cloud Storage bucket.
 */
@Service
public class GoogleCloudStorageBucketServiceImpl implements GoogleCloudStorageBucketService {

    private final Storage googleCloudStorage = StorageOptions.getDefaultInstance().getService();
    private static final String BUCKET_NAME = "votify_bucket"; // Initialize with your specific bucket name

    /**
     * Asynchronously uploads a file to Google Cloud Storage.
     *
     * @param file the MultipartFile object that contains the file to be uploaded
     * @return CompletableFuture<String> A future containing the result of the upload operation,
     *         either a success message or an exception in case of failure.
     * @throws IOException if an I/O error occurs while handling the file input stream
     */
    @Async
    public CompletableFuture<String> uploadFile(MultipartFile file) {
        try {
            String blobName = generateBlobName(file.getOriginalFilename());
            BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
            googleCloudStorage.create(blobInfo, file.getInputStream());
            return CompletableFuture.completedFuture("File uploaded successfully to the storage bucket: " + blobName);
        } catch (IOException e) {
            CompletableFuture<String> failedFuture = new CompletableFuture<>();
            failedFuture.completeExceptionally(e);
            return failedFuture;
        }
    }

    /**
     * Asynchronously deletes a file from Google Cloud Storage.
     *
     * @param blobName the name of the blob (file) to delete from the storage bucket
     * @return CompletableFuture<Boolean> A future that will complete with {@code true} if the file was successfully deleted,
     *         or {@code false} otherwise.
     */
    @Async
    public CompletableFuture<Boolean> deleteFile(String blobName) {
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        boolean result = googleCloudStorage.delete(blobId);
        return CompletableFuture.completedFuture(result);
    }

    /**
     * Generates a signed URL that allows for the temporary access to the specified blob in the storage bucket.
     *
     * @param blobName the name of the blob (file) to access
     * @param durationMinutes the duration in minutes for which the signed URL will be valid
     * @return URL a signed URL that can be used to access the blob
     */
    public URL generateSignedUrl(String blobName, int durationMinutes) {
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        return googleCloudStorage.signUrl(BlobInfo.newBuilder(blobId).build(),
                durationMinutes, TimeUnit.MINUTES,
                Storage.SignUrlOption.httpMethod(HttpMethod.GET));
    }

    /**
     * Generates a unique blob name for a file by appending the current system time to the original filename.
     * This helps in avoiding name collisions in the bucket.
     *
     * @param originalFilename the original filename of the file
     * @return String a unique blob name
     */
    private String generateBlobName(String originalFilename) {
        return "images/" + System.currentTimeMillis() + "-" + originalFilename;
    }
}
