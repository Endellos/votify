package com.example.votify.service.impl;
import com.google.cloud.storage.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

@Service
public class GcpStorageService {

    private static final String BUCKET_NAME = "votify_bucket"; // Use your bucket name
    private final Storage storage;
    @Autowired
    public GcpStorageService(Storage storage) {
        this.storage = storage;
    }


    public String uploadFile(MultipartFile file) throws IOException {
        String blobName = generateBlobName(file.getOriginalFilename());
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
        storage.create(blobInfo, file.getInputStream());
        return blobName;
    }


    public byte[] downloadFile(String blobName) throws IOException {
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        Blob blob = storage.get(blobId);
        if (blob == null) {
            throw new IOException("The file does not exist.");
        }
        return blob.getContent();
    }

    public boolean deleteFile(String blobName) {
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        return storage.delete(blobId);
    }

    public URL generateSignedUrl(String blobName, int durationMinutes) {
        BlobId blobId = BlobId.of(BUCKET_NAME, blobName);
        return storage.signUrl(BlobInfo.newBuilder(blobId).build(),
                durationMinutes, TimeUnit.MINUTES,
                Storage.SignUrlOption.httpMethod(HttpMethod.GET));
    }

    private String generateBlobName(String originalFilename) {
        return "images/" + System.currentTimeMillis() + "-" + originalFilename;
    }
}
