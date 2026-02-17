package com.wp.stepdefinitions;

import com.wp.base.BaseTest;
import com.wp.pages.HomePage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class WordPressSteps extends BaseTest {

    HomePage home;

    @Given("I launch the WordPress URL")
    public void launch() {
        home = new HomePage(driver);
    }

    @Then("I verify the page title")
    public void verify_title() {
        Assert.assertTrue(
                driver.getTitle().contains("WordPress.org"),
                "Title verification failed"
        );
    }

    @When("I mouse over Extend and click Get WordPress")
    public void click_get_wordpress() {
        home.hoverAndClickGetWordPress();
    }

    @Then("I verify middle text is {string}")
    public void verify_middle_text(String expected) {
        Assert.assertEquals(
                home.getMiddleText(),
                expected,
                "Middle text mismatch"
        );
    }

    @When("I go to Photo Directory and search {string}")
    public void search_photo(String photoName) {
        home.goToPhotoDirectory();
        home.searchPhoto(photoName);
    }

    @Then("I verify photos are displayed")
    public void verify_photos() {
        Assert.assertTrue(
                home.arePhotosDisplayed(),
                "Photos are not displayed"
        );
    }
}
