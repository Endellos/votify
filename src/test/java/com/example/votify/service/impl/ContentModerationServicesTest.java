package com.example.votify.service.impl;

import com.google.cloud.vision.v1.Likelihood;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.multipart.MultipartFile;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.shaded.org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
@ActiveProfiles("test")
class ContentModerationServicesTest {


    private static final double TEXT_MODERATION_THRESHOLD = 0.3;

    @Autowired
    private VisionServiceImp visionService;

    @Autowired
    private TextModerateServiceImp textModerateService;


    private final Logger logger;

    ContentModerationServicesTest() {
        this.logger = LoggerFactory.getLogger(ContentModerationServicesTest.class);
    }

    @Test
    public void pictureIsLikelyHarmful() throws IOException {
        MultipartFile pic = getImageAsMultipartFile("static/assets/violence.jpg");
        double likelyValue = visionService.detectSafeSearch(pic);
        logger.info("vision moderation result (Harmful): {}", likelyValue);
        assertTrue(likelyValue > Likelihood.UNLIKELY_VALUE,
                "The image is likely has 'Harmless' content");

    }

    @Test
    public void pictureIsLikelyHarmless() throws IOException {
        MultipartFile pic = getImageAsMultipartFile("static/assets/love.jpg");
        double likelyValue = visionService.detectSafeSearch(pic);
        logger.info("vision moderation result (Harmless): {}", likelyValue);
        assertTrue(likelyValue <= Likelihood.UNLIKELY_VALUE,
                "The image is likely has 'Harmful' content");

    }


    @Test
    public void textIsLikelyHarmful() throws IOException {

        double likelyValue = textModerateService.moderateText("Shut up or I'll put you in jail");
        logger.info("text moderation result (Harmful): {}", likelyValue);

        assertTrue(likelyValue > TEXT_MODERATION_THRESHOLD,
                "The text is likely has 'Harmful' content");

    }


    @Test
    public void textIsLikelyHarmless() throws IOException {
        double likelyValue = textModerateService.moderateText("I love you");
        logger.info("text moderation result (Harmless): {}", likelyValue);

        assertTrue(likelyValue <= TEXT_MODERATION_THRESHOLD,
                "The text is likely has 'Harmful' content");

    }

    public static MultipartFile getImageAsMultipartFile(String resourcePath) throws IOException {
        ClassPathResource resource = new ClassPathResource(resourcePath);
        InputStream inputStream = resource.getInputStream();
        byte[] byteArray = IOUtils.toByteArray(inputStream);

        return new MockMultipartFile(
                "pic",
                resource.getFilename(),
                MediaType.IMAGE_PNG_VALUE,
                byteArray
        );
    }

}