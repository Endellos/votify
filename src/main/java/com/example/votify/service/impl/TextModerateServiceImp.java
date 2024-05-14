package com.example.votify.service.impl;

import com.example.votify.service.contracts.TextModerateService;
import com.google.gson.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
public class TextModerateServiceImp implements TextModerateService {

    private static final String API_KEY = "AIzaSyAJVx-UYmIBvw8WsOLUPjAPI00MPqo78_o";
    private static final String URL = "https://language.googleapis.com/v1/documents:moderateText?key=" + API_KEY;

    private final Logger logger = LoggerFactory.getLogger(TextModerateService.class);
    private final Map<String, Integer> weights;

    public TextModerateServiceImp() {
        this.weights = initializeWeights();
    }

    private Map<String, Integer> initializeWeights() {
        Map<String, Integer> weights = new HashMap<>();
        weights.put("Toxic", 3);
        weights.put("Violent", 3);
        weights.put("Insult", 2);
        weights.put("Profanity", 1);
        weights.put("Derogatory", 1);
        weights.put("Sexual", 2);
        weights.put("Death, Harm & Tragedy", 2);
        weights.put("Firearms & Weapons", 2);
        weights.put("Public Safety", 1);
        weights.put("Health", 1);
        weights.put("Religion & Belief", 1);
        weights.put("Illicit Drugs", 2);
        weights.put("War & Conflict", 1);
        weights.put("Politics", 1);
        weights.put("Finance", 1);
        weights.put("Legal", 1);
        return weights;
    }

    public double moderateText(String text) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json; charset=utf-8");

        String requestBody = String.format(
                "{\"document\":{\"type\":\"PLAIN_TEXT\",\"content\":\"%s\"}}", text);

        HttpEntity<String> request = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response = restTemplate.exchange(URL, HttpMethod.POST, request, String.class);

        logger.info(response.getBody());

        JsonElement jsonElement = JsonParser.parseString(Objects.requireNonNull(response.getBody()));
        JsonArray moderationCategories = jsonElement.getAsJsonObject().getAsJsonArray("moderationCategories");

        double weightedTotal = 0.00;
        int weightSum = 0;

        for (JsonElement element : moderationCategories) {
            JsonObject category = element.getAsJsonObject();
            String name = category.get("name").getAsString();
            double confidence = category.get("confidence").getAsDouble();
            int weight = weights.getOrDefault(name, 1);

            weightedTotal += confidence * weight;
            weightSum += weight;
        }

        return weightSum > 0 ? weightedTotal / weightSum : 0;  // Guard against division by zero
    }
}
