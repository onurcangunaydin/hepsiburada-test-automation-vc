# Hepsiburada Test Automation

End-to-end UI test automation framework for [hepsiburada.com](https://www.hepsiburada.com) built with Selenium WebDriver and TestNG, following the Page Object Model pattern.

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 21 | Language |
| Selenium WebDriver | 4.27.0 | Browser automation |
| TestNG | 7.10.2 | Test framework |
| Allure | 2.29.0 | Test reporting |
| Maven | 3.x | Build & dependency management |

## Project Structure

```
src/
├── main/java/com/venhancer/
│   ├── base/
│   │   └── BasePage.java          # Abstract base class with common Selenium actions
│   ├── pages/
│   │   ├── HomePage.java          # Home page & search
│   │   ├── SearchResultsPage.java # Search results & brand filter
│   │   ├── ProductDetailPage.java # Product detail & add to cart
│   │   └── CartPage.java          # Cart verification
│   └── utils/
│       └── DriverManager.java     # Thread-safe WebDriver lifecycle management
└── test/java/com/venhancer/tests/
    ├── BaseTest.java              # Test setup & teardown
    └── SearchAndCartTest.java     # E2E test scenarios
```

## Test Scenarios

### E2E: Search, Filter and Add to Cart
1. Navigate to hepsiburada.com
2. Accept cookie consent
3. Search for "laptop"
4. Verify search results are displayed
5. Apply Apple brand filter
6. Verify filter is reflected in URL
7. Select a random in-stock Apple product
8. Verify product detail page is loaded
9. Add product to cart
10. Navigate to cart
11. Verify the selected product is present in the cart

## Prerequisites

- Java 21+
- Maven 3.x
- Google Chrome (latest)

## Getting Started

**Clone the repository**
```bash
git clone <repository-url>
cd hepsiburada-test-automation
```

**Install dependencies**
```bash
mvn clean install -DskipTests
```

## Running Tests

```bash
# Run all tests
mvn test

# Run and open Allure report
mvn test
mvn allure:serve
```

## Test Reports

Allure results are written to `target/allure-results` after each run.

```bash
# Serve interactive report in browser
mvn allure:serve

# Generate static report
mvn allure:report
# Output: target/site/allure-maven-plugin/index.html
```

## Architecture

### Page Object Model

Each page of the application is represented by a dedicated class that encapsulates its elements and actions. Tests interact only with page objects, not with Selenium directly.

```
Test → Page Object → BasePage → Selenium WebDriver
```

### BasePage

`BasePage` provides reusable Selenium actions inherited by all page classes:

| Method | Description |
|--------|-------------|
| `click(WebElement)` | Native Selenium click with explicit wait |
| `waitAndClick(WebElement)` | Click with automatic JS fallback on intercept |
| `jsClick(WebElement)` | JavaScript click |
| `waitAndSendKeys(WebElement, String)` | Type text with explicit wait |
| `waitForVisibility(WebElement)` | Wait until element is visible |
| `getText(WebElement)` | Get visible text of element |
| `refreshPage()` | Reload current page |
| `switchToNewWindow()` | Switch driver focus to newly opened tab |

### DriverManager

Thread-safe WebDriver management using `ThreadLocal`, enabling safe parallel test execution. Selenium Manager (built into Selenium 4.6+) automatically handles ChromeDriver binary download — no manual driver setup required.

