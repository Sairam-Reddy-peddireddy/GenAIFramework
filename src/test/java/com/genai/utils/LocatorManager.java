package com.genai.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openqa.selenium.By;

public class LocatorManager {
    private static JsonNode rootNode;

    public static void loadLocators(String jsonContent) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            rootNode = mapper.readTree(jsonContent);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse Locator JSON", e);
        }
    }

    public static By getBy(String key) {
        if (rootNode == null || !rootNode.has(key)) {
            throw new RuntimeException("Locator not found for key: " + key);
        }
        JsonNode node = rootNode.get(key);
        String type = node.get("type").asText().toLowerCase();
        String value = node.get("value").asText();

        switch (type) {
            case "id": return By.id(value);
            case "css": return By.cssSelector(value);
            case "xpath": return By.xpath(value);
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}