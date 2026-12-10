Feature: Find Charging Station

  As a Customer
  I want to find a charging station
  So that I can choose a suitable charging point

  Scenario Outline: View charging stations
    Given the charging network contains <number> charging stations
    When the customer views all charging stations
    Then <number> charging stations should be displayed to the customer

    Examples:
      | number |
      | 10     |
      | 0      |

  Scenario Outline: View AC and DC charging point status
    Given station "S001" has a charging point "P001" of type "<type>" with status "<status>"
    When the customer views charging points at station "S001"
    Then charging point "P001" should have type "<type>" and status "<status>"

    Examples:
      | type | status       |
      | AC   | available    |
      | DC   | occupied     |
      | AC   | out of order |
      | DC   | available    |

  Scenario Outline: View station prices
    Given station "<stationId>" has customer energy prices <acEnergy> and <dcEnergy> and parking prices <acParking> and <dcParking>
    When the customer views prices at station "<stationId>"
    Then the customer displayed energy prices should be <acEnergy> and <dcEnergy>
    And the customer displayed parking prices should be <acParking> and <dcParking>

    Examples:
      | stationId | acEnergy | dcEnergy | acParking | dcParking |
      | S001      | 0.30     | 0.50     | 0.05      | 0.10      |
      | S002      | 0.35     | 0.60     | 0.08      | 0.15      |
