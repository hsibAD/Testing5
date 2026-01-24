# SauceDemo Automated Tests

## Overview

This project contains automated tests for [SauceDemo](https://www.saucedemo.com/) using **Selenium WebDriver**, **TestNG**, **Log4j**, and **ExtentReports**.
The tests include login, add-to-cart, and checkout scenarios, with logging, screenshots on failures, and HTML reports.

---

## Testers

* Student 1
* Student 2
* Student 3

---

## Setup Instructions

### 1. Clone the repository

```bash
git clone https://github.com/hsibAD/Testing5
cd SauceDemoTest
```

### 2. Build the project

```bash
mvn clean install
```

### 3. Run the tests

```bash
mvn test
```

---

## Test Artifacts

### 1. HTML Report

* Generated automatically after test execution.
* Path: `test-output/ExtentReport.html`

**Screenshot of the report:**
![Extent Report Screenshot](screenshots/ExtentReport.png)

### 2. Logs

* All test execution logs are written to `logs/test.log`.
* Logs include:

    * Test start and end
    * Main test steps
    * Errors and failures

**logs:**
```
2026-01-17 04:54:38 INFO  LoginTest:53 - Starting validLoginTest
2026-01-17 04:54:39 INFO  LoginTest:64 - Login successful, navigated to inventory page
2026-01-17 04:54:39 INFO  LoginTest:77 - Starting addToCartTest
2026-01-17 04:54:40 INFO  LoginTest:83 - Item added to cart successfully
2026-01-17 04:54:40 INFO  LoginTest:96 - Starting checkoutTest
2026-01-17 04:54:40 INFO  LoginTest:113 - Checkout completed successfully
```

### 3. Screenshots

* Screenshots for failed tests are saved in the `screenshots/` folder.
* Example:
  ![Failed Test Screenshot](screenshots/checkoutTest.png)

---

## Notes


* ExtentReports and logs are automatically created; no manual configuration required.
* Ensure Chrome browser version matches the ChromeDriver version used.

---

## Project Structure

```
SauceDemoTest/
├── lib/               # External libraries (.jar files)
├── src/
│   ├── main/java/
│   └── test/java/
│       ├── pages/     # Page Objects
│       ├── tests/     # Test classes
│       └── utils/     # Utilities (Base, Listener, Screenshot)
├── logs/              # Log files
├── screenshots/       # Screenshots of failed tests
├── test-output/       # HTML reports
├── pom.xml            # Maven configuration
└── README.md
```

---

## References

* [Selenium WebDriver](https://www.selenium.dev/)
* [TestNG](https://testng.org/)
* [Log4j](https://logging.apache.org/log4j/2.x/)
* [ExtentReports](https://extentreports.com/)
