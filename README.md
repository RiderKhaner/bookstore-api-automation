# Bookstore API Automation

This project contains automated tests for the Bookstore API, written in **BDD style using Cucumber**.

## API

https://fakerestapi.azurewebsites.net/index.html

## Repository

https://github.com/RiderKhaner/bookstore-api-automation.git

## Technologies Used
- Java 17
- Maven
- Spring Boot
- JUnit
- Cucumber

## IDE
- IntelliJ IDEA

## Test Files
- **Feature Files:** `src/test/resources/features`
    - `Authors.feature`
    - `Books.feature`
- **Step Definitions:** `src/test/java/com/bookstore/stepdefs`
    - `BookstoreStepDef`
    - `VerificationStepDef`

## Test Execution
Tests can be executed by running the `CucumberTestRunner` class.

## Reports
- **CI/CD (for Jenkins) Reports:** Test reports are generated in `target/cucumber-reports/`. This folder also contains a basic HTML report that can be viewed locally.
- **Local Report Generation:** You can generate the same report locally as the one produced in Jenkins by running the `ReportBuilder` class. This will create the report and open it in your default browser.

## How to Run
1. Run tests via `CucumberTestRunner` class
2. Generate a report using `ReportBuilder` class (only locally).

## How to run tests with a specific tag
- **Set tag value for the `FILTER_TAGS_PROPERTY_NAME` property in `CucumberTestRunner` class to filter and execute specific tagged tests**
- **Available tags:**
    - @Test
    - @Books
    - @Authors
    - @HappyPath
    - @EdgeCase
- **Tags can be changed, removed and added in test definition files:**
    - `BookstoreStepDef`
    - `VerificationStepDef`