package com.genai.server;

import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class MockGenAIServer {
    private static WireMockServer wireMockServer;

    public static void start() {
        wireMockServer = new WireMockServer(9999); // Start server on localhost:8080
        wireMockServer.start();

        // 1. Stub /ai/locators (Mapping names to SauceDemo IDs)
        String locatorsJson = "{"
                + "\"username_field\": { \"type\": \"id\", \"value\": \"user-name\" },"
                + "\"password_field\": { \"type\": \"id\", \"value\": \"password\" },"
                + "\"login_button\":   { \"type\": \"id\", \"value\": \"login-button\" }"
                + "}";

        wireMockServer.stubFor(get(urlEqualTo("/ai/locators"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody(locatorsJson)));

        // 2. Stub /ai/gherkin (The Test Scenario)
        String featureFile = "Feature: AI Driven Login\n"
                + "  Scenario: Login to SwagLabs\n"
                + "    Given I am on the login page\n"
                + "    When I enter \"standard_user\" into \"username_field\"\n"
                + "    And I enter \"secret_sauce\" into \"password_field\"\n"
                + "    And I click \"login_button\"\n"
                + "    Then I log this run to AI";

        wireMockServer.stubFor(get(urlEqualTo("/ai/gherkin"))
                .willReturn(aResponse().withBody(featureFile)));

        // 3. Stub /ai/edge-cases
        wireMockServer.stubFor(get(urlEqualTo("/ai/edge-cases"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("{ \"cases\": [\"SQL Injection\", \"Empty String\", \"Unicode Chars\"] }")));

        // 4. Stub /ai/chat/with-usage (Accept POST logs)
        wireMockServer.stubFor(post(urlEqualTo("/ai/chat/with-usage"))
                .willReturn(aResponse().withStatus(200)));

        System.out.println(">>> Mock AI Server Started at http://localhost:8080");
    }

    public static void stop() {
        wireMockServer.stop();
    }
}