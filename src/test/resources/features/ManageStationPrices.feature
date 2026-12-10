Feature: Manage Station Prices

  As an Owner
  I want to manage station prices
  So that customers are charged correctly

  Scenario Outline: Set energy prices
    Given a charging station with ID "S001" exists for station prices
    When the owner sets the "<type>" energy price to <price> at station "S001"
    Then the "<type>" energy price at station "S001" should be <price>

    Examples:
      | type | price |
      | AC   | 0.30  |
      | DC   | 0.50  |

  Scenario Outline: Set parking prices
    Given a charging station with ID "S001" exists for station prices
    When the owner sets the "<type>" parking price to <price> at station "S001"
    Then the "<type>" parking price at station "S001" should be <price>

    Examples:
      | type | price |
      | AC   | 0.05  |
      | DC   | 0.10  |

  Scenario Outline: View station prices
    Given station "<stationId>" has energy prices <acEnergy> and <dcEnergy> and parking prices <acParking> and <dcParking>
    When the owner views prices at station "<stationId>"
    Then the displayed energy prices should be <acEnergy> and <dcEnergy>
    And the displayed parking prices should be <acParking> and <dcParking>

    Examples:
      | stationId | acEnergy | dcEnergy | acParking | dcParking |
      | S001      | 0.30     | 0.50     | 0.05      | 0.10      |
      | S002      | 0.35     | 0.60     | 0.08      | 0.15      |

  Scenario Outline: Update station prices
    Given a charging station with ID "S001" exists for station prices
    And the "<type>" energy price at station "S001" is <oldPrice>
    When the owner sets the "<type>" energy price to <newPrice> at station "S001"
    Then the "<type>" energy price at station "S001" should be <newPrice>

    Examples:
      | type | oldPrice | newPrice |
      | AC   | 0.30     | 0.40     |
      | DC   | 0.50     | 0.65     |
