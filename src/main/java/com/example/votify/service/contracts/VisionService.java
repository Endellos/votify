package com.example.votify.service.contracts;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface VisionService {
    double detectSafeSearch(MultipartFile file) throws IOException;
}
