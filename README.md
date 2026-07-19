# LevelingUpRound34

A comprehensive test automation framework demonstrating multiple automation approaches including Selenium WebDriver, REST API testing, and Playwright.

## 📋 Project Overview

This workspace contains educational demonstrations of test automation techniques across different technologies and patterns:
- **Selenium WebDriver** - UI automation with Java and TestNG
- **REST API Testing** - API testing with REST Assured
- **Playwright** - Modern browser automation with TypeScript

## 📁 Project Structure

### Java/Selenium Module (`LevelingUpRound34/`)

```
src/
├── main/java/
│   ├── demo/           # Demo implementations
│   ├── engine/         # Core automation engine (ActionsBot)
│   └── pages/          # Page Object Model implementations
│       ├── Login.java
│       └── Inventory.java
│
└── test/java/
    ├── botDemo/        # Bot-based tests (Sauce Demo app)
    │   └── SauceDemoTests.java
    ├── demo/           # Various demo test scenarios
    │   ├── BasicSeleniumTests.java
    │   ├── DuckDuckGoTests.java
    │   ├── SynchronizationTests.java
    │   └── AbstractionDemoSeleniumTests.java
    └── restAssuredDemo/
        └── RestAssuredTests.java
```

### Playwright Module (`playwrightDemo/`)

```
pages/
└── duckduckgo/
    └── home.ts         # Page Object for DuckDuckGo
tests/
└── example.spec.ts     # Playwright test specs
```

## 🛠️ Technologies & Dependencies

### Java Stack
- **Selenium WebDriver** 4.45.0 - Browser automation
- **TestNG** 7.12.0 - Test framework
- **REST Assured** 6.0.1 - API testing
- **JUnit Jupiter** 6.1.1 - Testing framework
- **Java** 25 - Source/target compilation

### Playwright
- **Playwright** 1.61.1 - Modern browser automation
- **Node.js** types for development

## 🧪 Core Components

### ActionsBot (Main Automation Engine)
Located in `src/main/java/engine/ActionsBot.java`, this class provides:
- `navigateTo(String url)` - Navigate to URLs
- `type(By locator, String text)` - Type text into elements
- `click(By locator)` - Click elements
- `assertUrl(String expectedUrl)` - Assert current URL
- **Fluent API** - All methods return `this` for method chaining

### Page Objects
- **Login** - Sauce Demo login page
- **Inventory** - Sauce Demo inventory page

### Test Examples

#### Sauce Demo Tests (`SauceDemoTests.java`)
```java
// Standard approach
public void successfulLoginTest() {
    Login loginPage = new Login(bot);
    loginPage.navigateTo();
    loginPage.login("standard_user", "secret_sauce");
    // assertions...
}

// Fluent approach
public void successfulLoginFluentTest() {
    new Login(bot)
        .navigateTo()
        .login("standard_user", "secret_sauce")
        .assertInventoryPageUrl();
}
```

## 🚀 Getting Started

### Prerequisites
- Java 25
- Maven
- Node.js (for Playwright tests)

### Build & Run

**Java Tests:**
```bash
mvn clean test
```

**Playwright Tests:**
```bash
cd playwrightDemo
npm test
```

## 📚 Test Patterns Demonstrated

1. **Page Object Model** - Encapsulating page interactions
2. **Fluent API Design** - Method chaining for readable tests
3. **Action Bot Pattern** - Centralized automation engine with explicit logging
4. **Synchronization** - Wait strategies for reliable tests
5. **REST API Testing** - API validation with REST Assured
6. **Modern E2E** - Playwright for modern browser testing

## 📝 Key Test Scenarios

- **Login Tests** - Sauce Demo authentication
- **DuckDuckGo Tests** - Search functionality
- **Synchronization Tests** - Explicit waits and implicit synchronization
- **REST API Tests** - Backend validation
- **Abstraction Demos** - Layered test architecture

## 🔍 Test Data & Resources

- `src/main/resources/` - Properties and dynamic object repositories
- `src/test/resources/` - Test data files
- `playwrightDemo/playwright-report/` - Test execution reports

## 📊 Build Artifacts

Compiled classes and test results are available in:
- `target/classes/` - Compiled main source
- `target/test-classes/` - Compiled test source
- `playwrightDemo/test-results/` - Playwright test results

## 🎯 Purpose

This workspace is designed for **learning and demonstration** of:
- Selenium WebDriver best practices
- Test automation design patterns
- API testing techniques
- Modern browser automation with Playwright
- Page Object Model implementation
- Fluent test API design

## 📦 Maven Configuration

- **Group ID**: `io.github.MohabMohie`
- **Artifact ID**: `LevelingUpRound34`
- **Version**: `1.0-SNAPSHOT`
- **Encoding**: UTF-8

---

**Note**: This is an educational project demonstrating various automation testing approaches and best practices.

