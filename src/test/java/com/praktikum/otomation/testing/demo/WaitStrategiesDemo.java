package com.praktikum.otomation.testing.demo;

import com.google.common.base.Function;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class WaitStrategiesDemo {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void demonstrateImplicitWait() {
        // Implicit wait: Set globally for the driver lifecycle
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        System.out.println("=== DEMONSTRATING IMPLICIT WAIT ===");
        driver.findElement(By.cssSelector("#start button")).click();

        // Driver will wait up to 10s automatically before throwing exception
        WebElement finishText = driver.findElement(By.id("finish"));
        System.out.println("Text found: " + finishText.getText());
        Assert.assertEquals(finishText.getText(), "Hello World!");
    }

    @Test
    public void demonstrateExplicitWait() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        System.out.println("\n=== DEMONSTRATING EXPLICIT WAIT ===");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.cssSelector("#start button")).click();

        // Wait specifically for this element's visibility
        WebElement finishText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));

        System.out.println("Text found with Explicit Wait: " + finishText.getText());
        Assert.assertEquals(finishText.getText(), "Hello World!");
    }

    @Test
    public void demonstrateFluentWait() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        System.out.println("\n=== DEMONSTRATING FLUENT WAIT ===");
        driver.findElement(By.cssSelector("#start button")).click();

        // Fluent Wait: More granular control over polling and exceptions
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class);

        WebElement finishText = fluentWait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                WebElement element = driver.findElement(By.id("finish"));
                if (element.isDisplayed()) {
                    return element;
                }
                return null;
            }
        });

        System.out.println("Text found with Fluent Wait: " + finishText.getText());
        Assert.assertEquals(finishText.getText(), "Hello World!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
