# EV Charging Network – Group 2

## Project Information

- Course: Requirements Engineering Project (REQEP)
- University: University of Applied Sciences Technikum Wien
- Semester: Winter Semester 2026/2027
- Team: Group 2
- Project: EV Charging Network

## Project Overview

The EV Charging Network project provides a system for
managing electric vehicle charging stations, charging points,
customer accounts, prepaid balances and charging sessions.

The project follows the Behavior-Driven Development (BDD)
approach using Gherkin, Cucumber and Java.

## Implemented Features

### Owner Features

- Manage Charging Stations
- Manage Charging Points
- Manage Station Prices
- Monitor Charging Network
- View Customer Accounts
- View EV Charging Ledger

### Customer Features

- Register Customer Account
- Manage Prepaid Account
- Find Charging Station
- Charge Electric Vehicle
- View EV Charging Ledger

## Technologies

- Java 23
- Apache Maven
- Cucumber 7.20.1
- Gherkin
- JUnit 4.13.2
- IntelliJ IDEA
- Git and GitHub

## Project Structure

    EV-Charging-Network-Group2/
    ├── src/
    │   ├── main/
    │   │   └── java/
    │   │       └── ev/
    │   │           └── Business Objects and Managers
    │   └── test/
    │       ├── java/
    │       │   └── steps/
    │       │       └── Step Definitions and Test Runner
    │       └── resources/
    │           └── features/
    │               └── Gherkin Feature Files
    ├── pom.xml
    ├── .gitignore
    └── README.md

## Business Objects

- ChargingStation
- ChargingStationManager
- ChargingPoint
- ChargingPointManager
- StationPrice
- StationPriceManager
- Customer
- CustomerManager
- PrepaidAccount
- PrepaidAccountManager
- ChargingSession
- ChargingSessionManager
- LedgerEntry
- LedgerManager

## Charging Cost Calculation

Charging costs consist of energy costs and parking costs.

Energy Cost = Energy Consumed (kWh) × Energy Price

Parking Cost = Duration (minutes) × Parking Price

Total Cost = Energy Cost + Parking Cost

The prices valid at the beginning of a charging session
are used for the calculation.

## Running the Tests

Requirements:

- JDK 23
- Apache Maven or IntelliJ IDEA with Maven support

Clone the repository:

    git clone https://github.com/aia-sudo/EV-Charging-Network-Group2.git

Open the project directory:

    cd EV-Charging-Network-Group2

Run all tests:

    mvn clean test

Alternatively, open the project in IntelliJ IDEA and
execute RunCucumberTest.java or use the Maven test lifecycle.

## Test Results

| Feature | Tests | Status |
|---|---:|---|
| Manage Charging Stations | 4 | Passed |
| Manage Charging Points | 15 | Passed |
| Manage Station Prices | 8 | Passed |
| Monitor Charging Network | 7 | Passed |
| Register Customer Account | 8 | Passed |
| Manage Prepaid Account | 4 | Passed |
| Find Charging Station | 8 | Passed |
| Charge Electric Vehicle | 9 | Passed |
| View Customer Accounts | 7 | Passed |
| View EV Charging Ledger | 8 | Passed |
| Total | 78 | Passed |

Latest verified test result:

- Tests: 78
- Failures: 0
- Errors: 0
- Skipped: 0
- Maven Build: SUCCESS

## Test Reports

Cucumber reports are generated in the target directory:

- target/cucumber-report.html
- target/cucumber-report.json

## Current Limitations

- Data is currently stored in memory.
- Owner and customer access control requires further validation.
- Station names must be verified for all charging ledger entries.
- Insufficient balance during an active charging session
  requires further handling.

## Development Approach

The project follows Behavior-Driven Development:

1. Define customer requirements.
2. Create epics and user stories.
3. Define Gherkin scenarios.
4. Implement step definitions.
5. Implement business objects.
6. Execute and validate automated tests.
7. Maintain the project using Git and GitHub.

## Project Status

All ten planned feature files have been implemented.
All 78 existing Cucumber tests passed successfully.

The project is maintained as part of the Requirements
Engineering Project course at FH Technikum Wien.
# EV-Charging-Network-Group2
Requirements Engineering Project - EV Charging Network - Group 2
