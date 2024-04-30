package com.example.votify.service.contracts;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.net.URL;
import java.util.concurrent.CompletableFuture;
@Service
public interface GoogleCloudStorageBucketService {
    CompletableFuture<String> uploadFile(MultipartFile file);
    CompletableFuture<Boolean> deleteFile(String blobName);
    URL generateSignedUrl(String blobName, int durationMinutes);
}
