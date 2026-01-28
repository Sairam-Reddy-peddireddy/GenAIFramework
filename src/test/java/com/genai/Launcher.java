package com.genai;

import com.genai.api.GenAIClient;
import com.genai.server.MockGenAIServer;
import com.genai.utils.LocatorManager;
import io.cucumber.core.cli.Main;

import java.util.List;

public class Launcher {
    public static void main(String[] args) {
        try {
            // 1. Start the Fake AI Server
            MockGenAIServer.start();

            // 2. Fetch Dynamic Data
            System.out.println("=== SETUP: Fetching Data from Mock AI ===");
            GenAIClient client = new GenAIClient();

            client.fetchAndSaveFeature();
            String locatorsJson = client.fetchLocators();
            LocatorManager.loadLocators(locatorsJson);

            List<String> edgeCases = client.fetchEdgeCases();
            System.out.println("Fetched Edge Cases to test later: " + edgeCases);

            // 3. Run Cucumber
            System.out.println("=== EXECUTION: Running Selenium ===");
            String[] cucumberArgs = new String[]{
                    "-g", "com.genai.steps",
                    "src/test/resources/features"
            };
            Main.run(cucumberArgs, Thread.currentThread().getContextClassLoader());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 4. Stop Server
            MockGenAIServer.stop();
        }
    }
}