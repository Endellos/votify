package com.example.votify.service.impl;

import com.example.votify.service.contracts.VisionService;
import com.google.cloud.vision.v1.*;
import com.google.protobuf.ByteString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class VisionServiceImp implements VisionService {

    private final ImageAnnotatorClient imageAnnotatorClient;

    @Autowired
    public VisionServiceImp(ImageAnnotatorClient imageAnnotatorClient) {
        this.imageAnnotatorClient = imageAnnotatorClient;
    }

    public int detectSafeSearch(MultipartFile file) throws IOException {
            ByteString imgBytes = ByteString.readFrom(file.getInputStream());

            Image img = Image.newBuilder().setContent(imgBytes).build();
            Feature feat = Feature.newBuilder().setType(Feature.Type.SAFE_SEARCH_DETECTION).build();
            AnnotateImageRequest request = AnnotateImageRequest.newBuilder()
                    .addFeatures(feat)
                    .setImage(img)
                    .build();

            BatchAnnotateImagesResponse response = imageAnnotatorClient.batchAnnotateImages(List.of(request));
            SafeSearchAnnotation annotation = response.getResponses(0).getSafeSearchAnnotation();

            return annotation.getAdultValue();

    }
}
