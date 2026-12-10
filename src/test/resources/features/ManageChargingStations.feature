Feature: Manage Charging Stations

  As an Owner
  I want to manage charging stations
  So that I can maintain the EV Charging Network

  Scenario: Successfully create a charging station
    Given no charging station with ID "S001" exists
    When the owner creates a charging station with ID "S001", name "Vienna Station" and location "Vienna"
    Then the charging station "S001" should exist

  Scenario: Reject a duplicate charging station
    Given a charging station with ID "S001" already exists
    When the owner attempts to create another charging station with ID "S001"
    Then the creation should be rejected

  Scenario: View all charging stations
    Given the following charging stations exist:
      | stationId | name                  | location     |
      | S001      | Vienna Station        | Vienna       |
      | S002      | Graz Station          | Graz         |
      | S003      | Linz Station          | Linz         |
      | S004      | Salzburg Station      | Salzburg     |
      | S005      | Innsbruck Station     | Innsbruck    |
      | S006      | Klagenfurt Station    | Klagenfurt   |
      | S007      | St. Poelten Station   | St. Poelten  |
      | S008      | Eisenstadt Station    | Eisenstadt   |
      | S009      | Bregenz Station       | Bregenz      |
      | S010      | Wiener Neustadt Station | Wiener Neustadt |
    When the owner views all charging stations
    Then 10 charging stations should be displayed

  Scenario: View an empty charging network
    Given no charging stations exist
    When the owner views all charging stations
    Then 0 charging stations should be displayed
