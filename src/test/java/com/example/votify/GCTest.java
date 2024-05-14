package com.example.votify;

import com.example.votify.service.contracts.TextModerateService;
import com.example.votify.service.contracts.VisionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.shaded.org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;

@SpringBootTest
@Testcontainers
public class GCTest {


    @Autowired
    private TextModerateService textModerateService;

    @Autowired
    private VisionService visionService;


    @Test
    public void testVisionAPI() throws IOException {
        MultipartFile file = getImageAsMultipartFile("static/assets/all-subthemes-back.png");
        System.out.println(visionService.detectSafeSearch(file));
    }

    public static MultipartFile getImageAsMultipartFile(String resourcePath) throws IOException {
        ClassPathResource resource = new ClassPathResource(resourcePath);
        InputStream inputStream = resource.getInputStream();
        byte[] byteArray = IOUtils.toByteArray(inputStream);

        return new MockMultipartFile(
                "file",
                resource.getFilename(),
                MediaType.IMAGE_PNG_VALUE,
                byteArray
        );
    }

    @Test
    public void moderateText() throws IOException {
        System.out.println("Confidence Avg: "+textModerateService.moderateText("Kill him till he dies!"));
    }


}
