package com.praktikum.otomation.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Login Page
 * URL: https://the-internet.herokuapp.com/login
 */
public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By flashMessage = By.id("flash");
    private By pageHeading = By.tagName("h2");
    private By logoutButton = By.cssSelector("a.button.secondary.radius");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ================= PAGE ACTION =================

    public void navigateToLoginPage() {
        driver.get("https://the-internet.herokuapp.com/login");
        wait.until(ExpectedConditions.presenceOfElementLocated(usernameField));
    }

    public void goToLoginPage() {
        navigateToLoginPage();
    }

    public void enterUsername(String username) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        element.clear();
        element.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        element.clear();
        element.sendKeys(password);
    }

    public void clickLoginButton() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        element.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Login with remember me
     * (Website ini tidak mendukung remember me → fallback ke login biasa)
     */
    public void loginWithRememberMe(String mail, String password) {
        login(mail, password);
    }

    // ================= VERIFICATION =================

    public String getFlashMessage() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(flashMessage));
        return element.getText();
    }

    public String getPageHeading() {
        return driver.findElement(pageHeading).getText();
    }

    public boolean isLoginButtonDisplayed() {
        return driver.findElement(loginButton).isDisplayed();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isLoginSuccess() {
        try {
            return driver.findElement(logoutButton).isDisplayed()
                    && getFlashMessage().contains("You logged into a secure area!");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLogoutSuccess() {
        try {
            return getFlashMessage().contains("You logged out of the secure area!");
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoginError() {
        return getFlashMessage();
    }

    /**
     * Tidak ada email validation di web ini
     */
    public String getEmailError() {
        return "";
    }

    public void logout() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        element.click();
    }
}
