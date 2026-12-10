Feature: Monitor Charging Network

  As an Owner
  I want to monitor the charging network
  So that I can keep track of its operating status

  Scenario Outline: View station status
    Given station "S001" has <available> available and <unavailable> unavailable charging points
    When the owner views the status of station "S001"
    Then the station status should be "<status>"

    Examples:
      | available | unavailable | status      |
      | 2         | 1           | available   |
      | 0         | 3           | unavailable |

  Scenario Outline: View charging point availability
    Given charging point "P001" has status "<status>"
    When the owner checks the availability of charging point "P001"
    Then the displayed charging point status should be "<status>"

    Examples:
      | status       |
      | available    |
      | occupied     |
      | out of order |

  Scenario Outline: View current prices
    Given station "<stationId>" has energy prices <acEnergy> and <dcEnergy> and parking prices <acParking> and <dcParking>
    When the owner views prices at station "<stationId>"
    Then the displayed energy prices should be <acEnergy> and <dcEnergy>
    And the displayed parking prices should be <acParking> and <dcParking>

    Examples:
      | stationId | acEnergy | dcEnergy | acParking | dcParking |
      | S001      | 0.30     | 0.50     | 0.05      | 0.10      |
      | S002      | 0.35     | 0.60     | 0.08      | 0.15      |
