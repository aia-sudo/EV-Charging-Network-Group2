Feature: Manage Prepaid Account

  As a Customer
  I want to manage my prepaid account
  So that I can pay for charging my electric vehicle

  Scenario Outline: Successfully top up prepaid balance
    Given customer "C001" has a prepaid balance of <initialBalance>
    When the customer tops up the account by <amount>
    Then the updated prepaid balance of customer "C001" should be <newBalance>

    Examples:
      | initialBalance | amount | newBalance |
      | 0.00           | 50.00  | 50.00      |
      | 20.00          | 30.00  | 50.00      |

  Scenario Outline: View prepaid account balance
    Given customer "C001" has a prepaid balance of <balance>
    When the customer views the prepaid balance
    Then the displayed prepaid balance should be <balance>

    Examples:
      | balance |
      | 0.00    |
      | 75.00   |
