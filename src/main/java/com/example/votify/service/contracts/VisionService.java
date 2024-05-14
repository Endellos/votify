package com.example.votify.service.contracts;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface VisionService {
    int detectSafeSearch(MultipartFile file) throws IOException;
}
