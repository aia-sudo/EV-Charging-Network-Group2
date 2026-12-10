Feature: Charge Electric Vehicle

  As a Customer
  I want to charge my electric vehicle
  So that I can use the EV Charging Network

  Scenario Outline: Successfully charge an electric vehicle
    Given a charging customer has a prepaid balance of 100.00
    And a charging point of type "<type>" is available for charging
    And the charging energy price is <energyPrice> and the parking price is <parkingPrice>
    When the customer charges <energy> kWh for <duration> minutes
    Then the total charging cost should be <totalCost>
    And the remaining prepaid balance should be <remainingBalance>
    And the charging point should be available again

    Examples:
      | type | energyPrice | parkingPrice | energy | duration | totalCost | remainingBalance |
      | AC   | 0.30        | 0.05         | 20     | 60       | 9.00      | 91.00            |
      | DC   | 0.50        | 0.10         | 30     | 30       | 18.00     | 82.00            |
      | AC   | 0.35        | 0.08         | 10     | 50       | 7.50      | 92.50            |
      | DC   | 0.60        | 0.15         | 40     | 20       | 27.00     | 73.00            |

  Scenario: Reject charging without prepaid balance
    Given a charging customer has a prepaid balance of 0.00
    And a charging point of type "AC" is available for charging
    When the customer attempts to start charging
    Then the charging request should be rejected

  Scenario Outline: Reject charging at an unavailable charging point
    Given a charging customer has a prepaid balance of 100.00
    And the selected charging point has status "<status>"
    When the customer attempts to start charging
    Then the charging request should be rejected

    Examples:
      | status       |
      | occupied     |
      | out of order |

  Scenario: Charging point becomes occupied during charging
    Given a charging customer has a prepaid balance of 100.00
    And a charging point of type "AC" is available for charging
    When the customer starts charging
    Then the selected charging point should be occupied

  Scenario: Apply prices from the beginning of charging
    Given a charging customer has a prepaid balance of 100.00
    And a charging point of type "AC" is available for charging
    And the charging energy price is 0.30 and the parking price is 0.05
    When the customer starts charging
    And the charging prices change to 0.50 and 0.10
    And the customer finishes charging after 20 kWh and 60 minutes
    Then the total charging cost should be 9.00
    And the remaining prepaid balance should be 91.00
