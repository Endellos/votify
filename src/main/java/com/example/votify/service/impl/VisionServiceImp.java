package com.example.votify.service.impl;

import com.example.votify.service.contracts.VisionService;
import com.google.cloud.vision.v1.*;
import com.google.protobuf.ByteString;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class VisionServiceImp implements VisionService {

    private final ImageAnnotatorClient imageAnnotatorClient;

    public VisionServiceImp(ImageAnnotatorClient imageAnnotatorClient) {
        this.imageAnnotatorClient = imageAnnotatorClient;
    }

    @Override
    public double detectSafeSearch(MultipartFile file) throws IOException {
        ByteString imgBytes = ByteString.readFrom(file.getInputStream());

        Image img = Image.newBuilder().setContent(imgBytes).build();
        Feature feat = Feature.newBuilder().setType(Feature.Type.SAFE_SEARCH_DETECTION).build();
        AnnotateImageRequest request = AnnotateImageRequest.newBuilder()
                .addFeatures(feat)
                .setImage(img)
                .build();

        BatchAnnotateImagesResponse response = imageAnnotatorClient.batchAnnotateImages(List.of(request));
        SafeSearchAnnotation annotation = response.getResponses(0).getSafeSearchAnnotation();

        return getOverallLikelyHood(annotation);
    }

    private double getOverallLikelyHood(SafeSearchAnnotation annotation) {
        int adultValue = annotation.getAdultValue();
        int violenceValue = annotation.getViolenceValue();
        int racyValue = annotation.getRacyValue();
        int spoofValue = annotation.getSpoofValue();
        int medicalValue = annotation.getMedicalValue();

        // Assign weights to each attribute
        double adultWeight = 0.3;
        double violenceWeight = 0.4;
        double racyWeight = 0.2;
        double spoofWeight = 0.05;
        double medicalWeight = 0.05;

        return (adultValue * adultWeight) +
                (violenceValue * violenceWeight) +
                (racyValue * racyWeight) +
                (spoofValue * spoofWeight) +
                (medicalValue * medicalWeight);
    }
}
