Feature: View EV Charging Ledger

  As a Customer or Owner
  I want to view the EV charging ledger
  So that I can monitor account activities and charging expenses

  Scenario Outline: View deposits in the charging ledger
    Given a ledger customer has made <number> deposits
    When the customer views the EV charging ledger
    Then <number> deposit entries should be displayed

    Examples:
      | number |
      | 0      |
      | 1      |
      | 3      |

  Scenario Outline: View charging session details
    Given a ledger customer has a prepaid balance of 100.00
    And a completed charging session at station "Vienna Station" with point "P001" of type "<type>"
    And the session consumed <energy> kWh in <duration> minutes
    And the session energy price was <energyPrice> and the parking price was <parkingPrice>
    When the customer views the EV charging ledger
    Then the ledger should display station "Vienna Station" and charging point "P001"
    And the ledger should display charging type "<type>"
    And the ledger should display <energy> kWh and <duration> minutes
    And the ledger should display energy costs of <energyCost>
    And the ledger should display parking costs of <parkingCost>
    And the ledger should display total costs of <totalCost>
    And the ledger balance should be <balance>

    Examples:
      | type | energy | duration | energyPrice | parkingPrice | energyCost | parkingCost | totalCost | balance |
      | AC   | 20     | 60       | 0.30        | 0.05         | 6.00       | 3.00        | 9.00      | 91.00   |
      | DC   | 30     | 30       | 0.50        | 0.10         | 15.00      | 3.00        | 18.00     | 82.00   |

  Scenario: View transactions in chronological order
    Given a ledger customer has deposits and charging expenses on different dates
    When the customer views the EV charging ledger
    Then the ledger entries should be sorted by date

  Scenario: Owner views a customer charging ledger
    Given customer "C001" has deposits and charging expenses in the ledger
    When the owner views the EV charging ledger of customer "C001"
    Then the owner should see the customer's deposits and charging expenses
    And the owner should see the customer's current balance

  Scenario: View an empty charging ledger
    Given a ledger customer has no transactions
    When the customer views the EV charging ledger
    Then the charging ledger should be empty
    And the ledger balance should be 0.00
