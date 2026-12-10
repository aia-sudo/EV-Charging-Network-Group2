Feature: Register Customer Account

  As a Customer
  I want to register a customer account
  So that I can use the EV Charging Network

  Scenario Outline: Successfully register a customer
    Given no customer with ID "<customerId>" exists
    When the customer registers with ID "<customerId>", first name "<firstName>", last name "<lastName>" and email "<email>"
    Then customer "<customerId>" should exist

    Examples:
      | customerId | firstName | lastName | email               |
      | C001       | Anna      | Bauer    | anna@example.com    |
      | C002       | Thomas    | Weber    | thomas@example.com  |
      | C003       | Sarah     | Wagner   | sarah@example.com   |
      | C004       | Michael   | Fischer  | michael@example.com |
      | C005       | Laura     | Berger   | laura@example.com   |

  Scenario: Reject a duplicate customer
    Given a customer with ID "C001" already exists
    When another customer attempts to register with ID "C001"
    Then the customer registration should be rejected

  Scenario: Create a prepaid account
    Given a customer with ID "C001" already exists
    When a prepaid account is created for customer "C001"
    Then customer "C001" should have a prepaid account

  Scenario: Verify the initial prepaid balance
    Given a customer with ID "C001" already exists
    When a prepaid account is created for customer "C001"
    Then the prepaid balance of customer "C001" should be 0.00
