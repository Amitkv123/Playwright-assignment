Feature: Royal Brothers Bike Booking Automation

  Scenario Outline: Validate bike availability with filters
    Given user opens Royal Brothers website
    When user selects city "<city>"
    And user selects pickup "<pickupDate>" "<pickupTime>"
    And user selects drop "<dropDate>" "<dropTime>"
    And user clicks on search
    Then selected date and time should be visible
    And user applies location filter "<location>"
    Then user collects and prints bike details


