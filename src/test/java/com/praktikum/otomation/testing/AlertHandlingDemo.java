package com.praktikum.otomation.testing.demo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertHandlingDemo {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void handleSimpleAlert() {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        System.out.println("=== TEST: SIMPLE ALERT ===");

        // Trigger the alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        // Switch to alert and get text
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);

        // Accept the alert (Click OK)
        alert.accept();

        // Verify result
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertEquals(result, "You successfully clicked an alert");
        System.out.println("Simple alert handled successfully\n");
    }

    @Test
    public void handleConfirmAlert() {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        System.out.println("=== TEST: CONFIRM ALERT ===");

        // Case 1: Accept (OK)
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        driver.switchTo().alert().accept();
        Assert.assertEquals(driver.findElement(By.id("result")).getText(), "You clicked: Ok");

        // Case 2: Dismiss (Cancel)
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        driver.switchTo().alert().dismiss();
        Assert.assertEquals(driver.findElement(By.id("result")).getText(), "You clicked: Cancel");

        System.out.println("Confirm alert (Accept/Dismiss) handled successfully\n");
    }

    @Test
    public void handlePromptAlert() {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        System.out.println("=== TEST: PROMPT ALERT ===");

        String inputText = "Gemini Automation Test";
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert alert = driver.switchTo().alert();
        System.out.println("Prompt text: " + alert.getText());

        // Type into the prompt and accept
        alert.sendKeys(inputText);
        alert.accept();

        // Verify result contains the typed text
        String result = driver.findElement(By.id("result")).getText();
        Assert.assertTrue(result.contains(inputText));
        System.out.println("Prompt alert handled successfully: " + result + "\n");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }
}

