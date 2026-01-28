package com.genai.steps;

import com.genai.api.GenAIClient;
import com.genai.utils.LocatorManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class StepDefinitions {
    WebDriver driver;
    GenAIClient client = new GenAIClient();

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @Given("I am on the login page")
    public void i_am_on_login_page() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("I enter {string} into {string}")
    public void i_enter_text(String text, String fieldName) {
        driver.findElement(LocatorManager.getBy(fieldName)).sendKeys(text);
    }

    @When("I click {string}")
    public void i_click(String fieldName) {
        driver.findElement(LocatorManager.getBy(fieldName)).click();
    }

    @Then("I log this run to AI")
    public void log_to_ai() {
        client.logUsage("Login Flow", "Success: Consumed dynamic locators for SauceDemo");
    }

    @After
    public void teardown() {
        if (driver != null) driver.quit();
    }
}