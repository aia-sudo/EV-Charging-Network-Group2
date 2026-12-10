Feature: View Customer Accounts

  As an Owner
  I want to view customer accounts
  So that I can monitor customer balances and top-ups

  Scenario Outline: View customer balances
    Given customer "<customerId>" has a prepaid balance of <balance> for owner review
    When the owner views the balance of customer "<customerId>"
    Then the prepaid balance displayed to the owner should be <balance>

    Examples:
      | customerId | balance |
      | C001       | 50.00   |
      | C002       | 75.00   |
      | C003       | 25.00   |
      | C004       | 100.00  |
      | C005       | 0.00    |

  Scenario Outline: View customer top-ups
    Given customer "C001" has made <number> top-ups
    When the owner views the top-up history of customer "C001"
    Then <number> top-ups should be displayed

    Examples:
      | number |
      | 2      |
      | 0      |
