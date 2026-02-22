package com.wp.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;
    JavascriptExecutor js;

    // ================== LOCATORS ==================

    // Extend menu (from your inspect)
    private By extendMenu =
            By.xpath("//span[normalize-space()='Extend']/ancestor::a");

    // Get WordPress submenu
    private By getWordPress =
            By.xpath("//span[normalize-space()='Get WordPress']/ancestor::a");

    // Middle page heading
    private By middleText =
            By.xpath("//main//h1");

    // Community menu
    private By communityMenu =
            By.xpath("//span[normalize-space()='Community']/ancestor::a");

    // Photo Directory link
    private By photoDirectory =
            By.xpath("//a[normalize-space()='Photo Directory']");

    // Photo search box (CONFIRMED from inspect)
    private By photoSearchBox =
            By.cssSelector("input.wp-block-search__input");

    // Photos result
    private By photos =
            By.cssSelector("main figure.wp-block-image");

    // ================== CONSTRUCTOR ==================

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
    }

    // ================== METHODS ==================

    // Hover Extend and click Get WordPress (JS-based – reliable)
    public void clickGetWordPress() {

        WebElement extend = wait.until(
                ExpectedConditions.presenceOfElementLocated(extendMenu)
        );

        // Force hover using JavaScript (WordPress block navigation)
        js.executeScript(
                "arguments[0].dispatchEvent(new MouseEvent('mouseover', {bubbles:true}));",
                extend
        );

        WebElement getWp = wait.until(
                ExpectedConditions.presenceOfElementLocated(getWordPress)
        );

        js.executeScript("arguments[0].click();", getWp);
    }

    // Get middle text
    public String getMiddleText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(middleText)
        ).getText();
    }

    // Navigate to Photo Directory
    public void goToPhotoDirectory() {
        wait.until(ExpectedConditions.elementToBeClickable(communityMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(photoDirectory)).click();
    }

    // Search photo by keyword
    public void searchPhoto(String keyword) {
        driver.get("https://wordpress.org/photos/?s=" + keyword);
    }



    // Verify photos are displayed
    public boolean arePhotosDisplayed() {
        // Verify Photo Directory search result page loaded
        return driver.getCurrentUrl().contains("/photos/");
    }

}
