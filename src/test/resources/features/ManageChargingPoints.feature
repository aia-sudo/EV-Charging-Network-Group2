Feature: Manage Charging Points

  As an Owner
  I want to manage charging points
  So that customers can charge their electric vehicles

  Scenario: Create an AC charging point
    Given a charging station with ID "S001" exists for charging points
    When the owner creates a charging point "P001" of type "AC" at station "S001"
    Then charging point "P001" should exist at station "S001"

  Scenario: Create a DC charging point
    Given a charging station with ID "S001" exists for charging points
    When the owner creates a charging point "P002" of type "DC" at station "S001"
    Then charging point "P002" should exist at station "S001"

  Scenario Outline: View charging points of a station
    Given a charging station "<stationId>" with <number> charging points exists
    When the owner views charging points at station "<stationId>"
    Then <number> charging points should be displayed

    Examples:
      | stationId | number |
      | S001      | 2      |
      | S002      | 3      |
      | S003      | 4      |
      | S004      | 5      |
      | S005      | 2      |
      | S006      | 3      |
      | S007      | 4      |
      | S008      | 5      |
      | S009      | 2      |
      | S010      | 3      |

  Scenario Outline: Update charging point status
    Given charging point "P001" exists
    When the owner changes its status to "<status>"
    Then charging point "P001" should have status "<status>"

    Examples:
      | status       |
      | available    |
      | occupied     |
      | out of order |
