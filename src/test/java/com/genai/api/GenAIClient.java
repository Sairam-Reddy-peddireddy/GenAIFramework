package com.genai.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class GenAIClient {
    private static final String BASE_URL = "http://localhost:9999";

    public void fetchAndSaveFeature() throws IOException {
        String featureContent = RestAssured.get(BASE_URL + "/ai/gherkin").asString();
        saveToFile("src/test/resources/features/dynamic.feature", featureContent);
    }

    public String fetchLocators() throws IOException {
        String json = RestAssured.get(BASE_URL + "/ai/locators").asString();
        saveToFile("output/locators.json", json);
        return json;
    }

    public List<String> fetchEdgeCases() {
        return RestAssured.get(BASE_URL + "/ai/edge-cases").jsonPath().getList("cases");
    }

    public void logUsage(String prompt, String details) {
        String payload = String.format("{\"prompt\": \"%s\", \"details\": \"%s\"}", prompt, details);
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(payload)
                .post(BASE_URL + "/ai/chat/with-usage");
        System.out.println("Logged usage to AI: " + details);
    }

    private void saveToFile(String filepath, String content) throws IOException {
        File file = new File(filepath);
        file.getParentFile().mkdirs();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        }
    }
}