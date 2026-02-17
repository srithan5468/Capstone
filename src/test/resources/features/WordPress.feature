Feature: WordPress Automation

  Scenario: Verify Photo Directory
    Given I launch the WordPress URL
    Then I verify the page title
    When I mouse over Extend and click Get WordPress
    Then I verify middle text is "Get WordPress"
    When I go to Photo Directory and search "nature"
    Then I verify photos are displayed
