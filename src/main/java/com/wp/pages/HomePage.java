package com.wp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    // Top menu
    By extendMenu = By.xpath("//a[normalize-space()='Extend']");

    // Get WordPress page
    By heading = By.xpath("//h1[contains(text(),'Get WordPress')]");

    // Community → Photo Directory
    By community = By.xpath("//a[normalize-space()='Community']");
    By photoDirectory = By.xpath("//a[normalize-space()='Photo Directory']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Step 3
    public void hoverAndClickGetWordPress() {

        // Hover on Extend menu
        WebElement extend = wait.until(
                ExpectedConditions.visibilityOfElementLocated(extendMenu)
        );
        new Actions(driver).moveToElement(extend).perform();

        // Locate Get WordPress link directly by href
        By getWpLink = By.cssSelector("a[href='https://wordpress.org/download/']");

        WebElement getWP = wait.until(
                ExpectedConditions.presenceOfElementLocated(getWpLink)
        );

        // Use JavaScript click to bypass overlay
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", getWP);

        // Confirm navigation
        wait.until(ExpectedConditions.urlContains("download"));
    }



    // Step 4
    public String getMiddleText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(heading)
        ).getText();
    }

    // Step 5
    public void goToPhotoDirectory() {
        WebElement communityMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(community)
        );

        new Actions(driver).moveToElement(communityMenu).perform();

        wait.until(
                ExpectedConditions.elementToBeClickable(photoDirectory)
        ).click();
    }

    // Step 6
    public void searchPhoto(String name) {

        By photoSearch = By.xpath("//input[contains(@placeholder,'Search')]");

        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(photoSearch)
        );

        search.clear();
        search.sendKeys(name);
        search.sendKeys(Keys.ENTER);
    }


    // Step 7
    public boolean arePhotosDisplayed() {

        By photoResults = By.xpath("//a[contains(@href,'/photos/')]");

        wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(photoResults, 0)
        );

        return driver.findElements(photoResults).size() > 0;
    }

}
