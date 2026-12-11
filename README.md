# Selenium Cucumber TestNG Automation Framework

A modular, maintainable UI test automation framework built with **Java 25 (Microsoft Build of OpenJDK)**, **Selenium WebDriver 4**, **Cucumber BDD**, and **TestNG**. Designed around the **Page Object Model (POM)** with dynamic locator strategies, thread-safe driver management, live catalog price auditing, and CI/CD tag execution support.

---

## Tech Stack

* **Language:** Java (OpenJDK 25 LTS / Target Bytecode 17)
* **UI Automation:** Selenium WebDriver 4.25.0
* **BDD Framework:** Cucumber JVM 7.18.1
* **Test Runner & Assertions:** TestNG 7.10.2
* **Build & Dependency Management:** Apache Maven (`maven-surefire-plugin`)
* **Reporting:** Cucumber Built-in HTML & JSON Reports with embedded failure screenshots and runtime audit logs

---

## Key Architectural Highlights

* **Clean Page Object Model (POM):** Strict separation between page interactions/locators (`com.framework.pages`) and test assertions (`com.framework.stepDefinitions`).
* **Thread-Safe WebDriver Management:** `DriverFactory` uses `ThreadLocal<WebDriver>` to isolate browser sessions cleanly across execution threads, with Chrome preferences configured to suppress password-manager popups.
* **Centralized Synchronization & Base Helpers (`BasePage`):**
  * Explicit `WebDriverWait` wrappers (`click`, `sendKeys`, `getText`, `getPageTitleText`) to prevent race conditions across page transitions.
  * Native Selenium 4 `SearchContext` helpers (`getShadowElement` and `getNestedShadowElement`) ready for single and nested Shadow DOM components.
  * Dynamic XPath lookup utilities for locating items and prices by visible product label without hardcoding catalog data.
* **Dynamic Price Auditing & Stakeholder Logs:** Captures live catalog prices on the Inventory screen, validates consistency across the Cart and Checkout Overview screens (including 8% tax and grand total calculations), and embeds an itemized breakdown directly into the HTML report via `Scenario.log()`.
* **Automatic Failure Diagnostics:** Cucumber `@After` hook automatically captures and attaches PNG screenshots to failed scenarios in the HTML report.
* **CI/CD Ready Execution:** Parameterized via Maven Surefire (`testng.xml`) to support environment switching (`-Denv`), headless execution (`-Dheadless`), and Cucumber tag filtering (`-Dcucumber.filter.tags`).

---

## Project Structure

```text
selenium-cucumber-framework/
├── src/
│   ├── main/
│   │   ├── java/com/framework/
│   │   │   ├── base/
│   │   │   │   └── BasePage.java                 # Shared waits, Shadow DOM & dynamic helpers
│   │   │   ├── pages/
│   │   │   │   ├── LoginPage.java                # Authentication screen model
│   │   │   │   ├── InventoryPage.java            # Product catalog & cart navigation
│   │   │   │   ├── CartPage.java                 # Cart verification & checkout trigger
│   │   │   │   ├── CheckoutStepOnePage.java      # Customer shipping details form
│   │   │   │   ├── CheckoutStepTwoPage.java      # Order summary, subtotal & tax validation
│   │   │   │   └── CheckoutCompletePage.java     # Order confirmation screen
│   │   │   └── utils/
│   │   │       ├── ConfigReader.java             # Environment properties loader
│   │   │       └── DriverFactory.java            # ThreadLocal WebDriver & browser options
│   │   └── resources/
│   └── test/
│       ├── java/com/framework/
│       │   ├── hooks/
│       │   │   └── Hooks.java                    # Driver lifecycle & failure screenshots
│       │   ├── runners/
│       │   │   └── TestRunner.java               # TestNG + Cucumber execution & reporting config
│       │   └── stepDefinitions/
│       │       ├── LoginSteps.java               # Authentication step definitions
│       │       └── CheckoutSteps.java            # End-to-end checkout & price audit steps
│       └── resources/
│           ├── features/
│           │   ├── login.feature                 # Positive & negative login scenarios
│           │   └── checkout.feature              # End-to-end purchase flow scenario
│           └── testng.xml                        # TestNG suite configuration for Maven Surefire
├── .gitignore
└── pom.xml
```

---

## Getting Started

### Prerequisites
* **JDK 17+** (Tested on Microsoft Build of OpenJDK 25 LTS)
* **Apache Maven 3.8+**
* **Google Chrome** (Selenium Manager automatically resolves the matching ChromeDriver binary)

### Running Tests via Maven

Run the full test suite (defaults to `env=qa`, `headless=false`):
```bash
mvn test
```

Run tests filtered by Cucumber tags:
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

Run with tag expressions and headless mode (ideal for CI/CD pipelines):
```bash
mvn test -Dcucumber.filter.tags="@smoke and not @negative" -Dheadless=true
```

---

## Test Reports

After each test run, Cucumber generates a self-contained HTML report and a machine-readable JSON report in the `target/` directory:

* **HTML Report:** `target/cucumber-reports/cucumber-report.html` *(includes step timings, captured catalog price breakdowns, and embedded failure screenshots)*
* **JSON Report:** `target/cucumber-reports/cucumber.json` *(ready for CI/CD archival or dashboard ingestion)*
