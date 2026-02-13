Feature: Player goals

  Scenario:  Validate Goals

    Given I go to wikipedia
    When I search "Bolivia national football team"
    Then the "Máximos goleadores" paragraph is displayed
#    And "Marcelo Moreno" player goals is "31"

