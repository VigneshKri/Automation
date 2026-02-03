# Playwright Test Automation Framework

A robust, scalable, and maintainable test automation framework built with **Playwright** and **Java**. This framework follows the Page Object Model (POM) design pattern and includes integrated reporting, CI/CD support, and cross-browser testing capabilities.

---

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [CI/CD Integration](#cicd-integration)
- [Writing Tests](#writing-tests)
- [Best Practices](#best-practices)

---

## ✨ Features

- **Cross-Browser Testing**: Support for Chromium, Firefox, and WebKit browsers
- **Page Object Model**: Clean separation of test logic and page interactions
- **Extent Reports**: Beautiful HTML reports with screenshots on failure
- **Parallel Execution**: TestNG-based parallel test execution support
- **Data-Driven Testing**: Dynamic test data generation utilities
- **API Testing**: REST Assured integration for API testing
- **CI/CD Ready**: Jenkins pipeline configuration included
- **Screenshot on Failure**: Automatic screenshot capture for failed tests
- **Singleton Pattern**: Efficient page object management
- **Headless Mode**: Configurable headless browser execution

---

## 🛠 Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Programming Language |
| Playwright | 1.56.0 | Browser Automation |
| TestNG | 7.11.0 | Test Framework |
| Maven | 3.x | Build Tool |
| Extent Reports | 5.1.2 | Test Reporting |
| REST Assured | 5.5.6 | API Testing |
| Lombok | 1.18.42 | Boilerplate Reduction |
| Apache Commons Lang | 3.19.0 | Utility Functions |

---

## 📁 Project Structure

```
playwright/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── core/
│   │   │       ├── BaseFramework.java      # Core framework with singleton pattern
│   │   │       ├── BasePage.java           # Base page with common actions
│   │   │       ├── constants/
│   │   │       │   └── Constants.java      # Framework constants
│   │   │       ├── model/
│   │   │       │   └── LoginData.java      # Test data models
│   │   │       ├── pages/
│   │   │       │   └── DemoPage.java       # Page object classes
│   │   │       ├── reports/
│   │   │       │   ├── ExtentLogger.java        # Logging utilities
│   │   │       │   ├── ExtentReportManager.java # Report configuration
│   │   │       │   └── ExtentTestListener.java  # TestNG listener
│   │   │       └── utils/
│   │   │           └── TestDataUtils.java  # Test data utilities
│   │   └── resources/
│   └── test/
│       └── java/
│           └── com/sample/
│               ├── BaseTest.java           # Test base class
│               └── tests/
│                   ├── ApiTest.java        # API test examples
│                   └── SampleTest.java     # Sample UI tests
├── test-output/
│   ├── ExtentReports/                      # HTML test reports
│   └── screenshots/                        # Failure screenshots
├── target/                                 # Build artifacts
├── Jenkinsfile                             # CI/CD pipeline
├── pom.xml                                 # Maven configuration
├── testng.xml                              # TestNG suite configuration
└── README.md                               # This file
```

---

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- **Java JDK 21** or higher
- **Maven 3.6+**
- **Git** (for version control)
- **IDE**: IntelliJ IDEA or VS Code (recommended)

---

## 🚀 Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd playwright
   ```

2. **Install dependencies**
   ```bash
   mvn clean install -DskipTests
   ```

3. **Install Playwright browsers**
   ```bash
   mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
   ```

---

## ⚙️ Configuration

### TestNG Configuration (`testng.xml`)

Configure test suites, browser settings, and parallel execution:

```xml
<suite name="Playwright Test Suite" verbose="2" parallel="none">
    <listeners>
        <listener class-name="core.reports.ExtentTestListener"/>
    </listeners>
    
    <parameter name="browser" value="chromium"/>
    <parameter name="headless" value="true"/>
    <parameter name="baseUrl" value="https://example.com"/>
    
    <test name="Sample Tests">
        <parameter name="environment" value="QA"/>
        <classes>
            <class name="com.sample.tests.SampleTest"/>
        </classes>
    </test>
</suite>
```

### Supported Browsers

| Browser | Parameter Value |
|---------|-----------------|
| Chrome/Chromium | `chromium` |
| Firefox | `firefox` |
| Safari/WebKit | `webkit` |

---

## 🏃 Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run with Specific Browser
```bash
mvn clean test -Dbrowser=firefox
```

### Run in Headed Mode (with browser UI)
```bash
mvn clean test -Dheadless=false
```

### Run Specific Test Class
```bash
mvn clean test -Dtest=SampleTest
```

### Run with Custom TestNG Suite
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### Run Specific Test Groups
```bash
mvn clean test -Dgroups=smoke
```

---

## 📊 Test Reports

### Extent Reports

After test execution, reports are generated at:
```
test-output/ExtentReports/ExtentReport.html
```

Features:
- Test execution summary with pass/fail statistics
- Step-by-step test execution logs
- Screenshots embedded for failed tests
- System information (OS, Java version, browser)
- Test categorization and filtering

### TestNG Reports

Default TestNG reports are available at:
```
target/surefire-reports/index.html
```

### Screenshots

Failed test screenshots are saved at:
```
test-output/screenshots/
```

---

## 🔄 CI/CD Integration

### Jenkins Pipeline

The framework includes a ready-to-use `Jenkinsfile` with:

- **Parameterized builds**: Browser selection, headless mode toggle
- **Multi-stage pipeline**: Checkout → Setup → Install → Test → Report
- **Artifact archiving**: Test reports and screenshots
- **Build notifications**: Email notifications on failure

#### Jenkins Parameters

| Parameter | Default | Description |
|-----------|---------|-------------|
| `BROWSER` | chromium | Browser for test execution |
| `HEADLESS` | true | Run in headless mode |
| `TEST_SUITE` | testng.xml | TestNG suite file |

---

## ✍️ Writing Tests

### Creating a Page Object

```java
package core.pages;

import com.microsoft.playwright.Locator;
import core.BasePage;
import core.BaseFramework;

public class LoginPage extends BasePage {
    
    // Locators
    private Locator usernameField() {
        return getPageObject().locator("#username");
    }
    
    private Locator passwordField() {
        return getPageObject().locator("#password");
    }
    
    private Locator loginButton() {
        return getPageObject().locator("#login-btn");
    }
    
    // Actions
    public void login(String username, String password) {
        waitAndFill(usernameField(), username);
        waitAndFill(passwordField(), password);
        waitAndClick(loginButton());
    }
}
```

### Creating a Test Class

```java
package com.sample.tests;

import com.sample.BaseTest;
import core.pages.LoginPage;
import core.reports.ExtentLogger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    
    @Test(description = "Verify successful login", groups = {"smoke", "regression"})
    public void testSuccessfulLogin() {
        ExtentLogger.assignAuthor("QA Team");
        ExtentLogger.assignCategory("Smoke");
        
        ExtentLogger.step("Navigate to login page");
        getPageObject().navigate("https://example.com/login");
        
        ExtentLogger.step("Enter credentials and login");
        getPage(LoginPage.class).login("user@example.com", "password123");
        
        ExtentLogger.step("Verify dashboard is displayed");
        Assert.assertTrue(getPageObject().url().contains("/dashboard"));
        ExtentLogger.pass("Login successful");
    }
}
```

### Using Test Data Utilities

```java
LoginData loginData = TestDataUtils.generateLoginData();
System.out.println(loginData.getName());
System.out.println(loginData.getEmail());
```

---

## 📌 Best Practices

1. **Page Objects**: Keep all locators and page-specific actions in page classes
2. **Test Independence**: Each test should be independent and not rely on other tests
3. **Meaningful Names**: Use descriptive names for tests and methods
4. **Test Groups**: Categorize tests using TestNG groups (`smoke`, `regression`, `sanity`)
5. **Logging**: Use `ExtentLogger` for detailed test step logging
6. **Data-Driven**: Use data providers for data-driven testing
7. **Assertions**: Use meaningful assertion messages
8. **Clean Up**: Ensure proper cleanup in `@After` methods

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -m 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License.

---

## 📞 Support

For questions or issues, please create an issue in the repository or contact the QA team.
