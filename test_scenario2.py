import time
import pytest

from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.common.action_chains import ActionChains
from selenium.webdriver.common.keys import Keys
from selenium.webdriver.chrome.options import Options
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC


def test_wordpress_themes_navigation_and_search():

    # ---------- Browser Setup ----------
    chrome_options = Options()
    chrome_options.binary_location = "/Applications/Google Chrome .app/Contents/MacOS/Google Chrome"

    driver = webdriver.Chrome(options=chrome_options)
    wait = WebDriverWait(driver, 30)
    driver.maximize_window()

    try:
        # ---------- Step 1: Launch URL & verify title ----------
        driver.get("https://wordpress.org/")
        wait.until(EC.title_contains("WordPress"))
        assert "WordPress" in driver.title

        # ---------- Step 2: Mouse over Extend → Themes ----------
        extend_menu = wait.until(
            EC.visibility_of_element_located((By.LINK_TEXT, "Extend"))
        )
        ActionChains(driver).move_to_element(extend_menu).perform()

        themes_link = wait.until(
            EC.element_to_be_clickable((By.LINK_TEXT, "Themes"))
        )
        themes_link.click()

        wait.until(EC.title_contains("Theme Directory"))
        assert "Theme Directory" in driver.title

        # ---------- Step 3: Search for a theme ----------
        search_input = wait.until(
            EC.visibility_of_element_located((By.ID, "wp-block-search__input-8"))
        )

        search_input.clear()
        search_input.send_keys("Astra")
        search_input.send_keys(Keys.ENTER)

        # ---------- Step 4: Verify search results ----------
        wait.until(EC.url_contains("/themes/search/"))

        result_text = wait.until(
            EC.visibility_of_element_located(
                (By.CLASS_NAME, "wp-block-wporg-query-total")
            )
        ).text

        # Example: "28 themes"
        assert "themes" in result_text.lower()

    finally:
        time.sleep(3)
        driver.quit()
