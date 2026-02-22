package com.wp.stepdefinitions;

import org.testng.Assert;

import com.wp.base.BaseTest;
import com.wp.pages.HomePage;

import io.cucumber.java.en.*;

public class WordPressSteps extends BaseTest {

    HomePage home;

    @Given("I launch the WordPress URL")
    public void launch_url() {
        driver.get("https://wordpress.org/");
        home = new HomePage(driver);
    }

    @When("I mouse over Extend and click Get WordPress")
    public void click_get_wordpress() {
        home.clickGetWordPress();
    }

    @Then("I verify middle text is {string}")
    public void verify_middle_text(String expectedText) {
        String actualText = home.getMiddleText();
        Assert.assertEquals(actualText, expectedText);
    }

    @When("I go to Photo Directory and search {string}")
    public void search_photo(String keyword) {
        home.goToPhotoDirectory();
        home.searchPhoto(keyword);
    }

    @Then("I verify photos are displayed")
    public void verify_photos() {
        Assert.assertTrue(home.arePhotosDisplayed());
    }
}
