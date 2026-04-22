package com.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginPageTest {
    
    private WebDriver driver;
    private static final String LOGIN_PAGE_URL = "file:///C:/Users/Hari%20Ram/Documents/New%20folder%20(2)/index.html";
    
    @BeforeClass
    public void setup() {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }
    
    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    @Test
    public void testLoginPageLoads() {
        driver.get(LOGIN_PAGE_URL);
        
        // Verify page title
        Assert.assertTrue(driver.getTitle().contains("Login"), "Page title should contain 'Login'");
        
        // Verify heading is present
        WebElement heading = driver.findElement(By.tagName("h1"));
        Assert.assertEquals(heading.getText(), "Login", "Heading should be 'Login'");
    }
    
    @Test
    public void testUsernameFieldExists() {
        driver.get(LOGIN_PAGE_URL);
        
        // Verify username field exists
        WebElement usernameField = driver.findElement(By.id("username"));
        Assert.assertNotNull(usernameField, "Username field should exist");
        Assert.assertTrue(usernameField.isDisplayed(), "Username field should be displayed");
    }
    
    @Test
    public void testPasswordFieldExists() {
        driver.get(LOGIN_PAGE_URL);
        
        // Verify password field exists
        WebElement passwordField = driver.findElement(By.id("password"));
        Assert.assertNotNull(passwordField, "Password field should exist");
        Assert.assertTrue(passwordField.isDisplayed(), "Password field should be displayed");
        Assert.assertEquals(passwordField.getAttribute("type"), "password", "Field type should be password");
    }
    
    @Test
    public void testLoginButtonExists() {
        driver.get(LOGIN_PAGE_URL);
        
        // Verify login button exists
        WebElement loginButton = driver.findElement(By.id("loginBtn"));
        Assert.assertNotNull(loginButton, "Login button should exist");
        Assert.assertTrue(loginButton.isDisplayed(), "Login button should be displayed");
        Assert.assertEquals(loginButton.getAttribute("value"), "Login", "Button value should be 'Login'");
    }
    
    @Test
    public void testFormSubmission() {
        driver.get(LOGIN_PAGE_URL);
        
        // Fill username and password
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        
        usernameField.sendKeys("testuser");
        passwordField.sendKeys("password123");
        
        // Verify values are entered
        Assert.assertEquals(usernameField.getAttribute("value"), "testuser", "Username should be 'testuser'");
        Assert.assertEquals(passwordField.getAttribute("value"), "password123", "Password should be filled");
    }
    
    @Test
    public void testUsernameFieldIsRequired() {
        driver.get(LOGIN_PAGE_URL);
        
        // Verify username field has required attribute
        WebElement usernameField = driver.findElement(By.id("username"));
        Assert.assertTrue(usernameField.getAttribute("required") != null, "Username field should be required");
    }
    
    @Test
    public void testPasswordFieldIsRequired() {
        driver.get(LOGIN_PAGE_URL);
        
        // Verify password field has required attribute
        WebElement passwordField = driver.findElement(By.id("password"));
        Assert.assertTrue(passwordField.getAttribute("required") != null, "Password field should be required");
    }
}
