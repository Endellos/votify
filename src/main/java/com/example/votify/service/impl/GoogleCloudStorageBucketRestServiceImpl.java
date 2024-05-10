package com.example.votify.service.impl;

import com.example.votify.service.contracts.GoogleCloudStorageBucketRestService;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.*;
import org.slf4j.Logger;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;


@Service
public class GoogleCloudStorageBucketRestServiceImpl implements GoogleCloudStorageBucketRestService {
    private static final String BUCKET_NAME = "votify_bucket";
    private static final String KEY_PATH = "src/main/resources/valid-dragon-388714-f724ccca2a7e.json";
    private final GoogleCredentials credentials = GoogleCredentials.fromStream(new FileInputStream(KEY_PATH));
    private final Storage googleCloudStorage = StorageOptions.newBuilder().setCredentials(credentials).build().getService();
    Logger logger = org.slf4j.LoggerFactory.getLogger(this.getClass());

    public GoogleCloudStorageBucketRestServiceImpl() throws IOException {}

    @Async
    public CompletableFuture<String> uploadFile(MultipartFile file) {
        try {
            String blobName = generateBlobName(file.getOriginalFilename());
            BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
            googleCloudStorage.createFrom(blobInfo, file.getInputStream());
            URL publicUrl = generateSignedUrl(blobName, 5);
            logger.info("Public URL: " + publicUrl);
            return CompletableFuture.completedFuture(publicUrl.toString());
        } catch (IOException e) {
            CompletableFuture<String> failedFuture = new CompletableFuture<>();
            failedFuture.completeExceptionally(e);
            return failedFuture;
        }
    }

    @Async
    public CompletableFuture<Boolean> deleteFile(String blobName) {
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        boolean result = googleCloudStorage.delete(blobId);
        return CompletableFuture.completedFuture(result);
    }

    public URL generateSignedUrl(String blobName, int durationMinutes) {
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        return googleCloudStorage.signUrl(BlobInfo.newBuilder(blobId).build(), durationMinutes,
                TimeUnit.MINUTES, Storage.SignUrlOption.httpMethod(HttpMethod.GET));
    }

    private String generateBlobName(String originalFilename) {
        final String uuid = UUID.randomUUID().toString();
        return "https://storage.cloud.google.com/votify_bucket/images/" + uuid + "-" + originalFilename;
    }
}