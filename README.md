# Boilerplate Selenium TestNG Log4j2 ExtentReport

This is a robust automation testing boilerplate project using **Selenium WebDriver**, **TestNG**, **Log4j2**, and **ExtentReports**. It follows the **Page Object Model (POM)** design pattern to ensure maintainability and scalability.

## 🚀 Features

- **Selenium WebDriver 4**: For browser automation.
- **TestNG**: For test execution and management (annotations, assertions, suites).
- **Page Object Model (POM)**: Organized page classes and test classes.
- **Log4j2**: Centralized logging for better debugging and traceability.
- **ExtentReports 5**: Generates beautiful, interactive HTML reports with screenshots on failure.
- **Helper Utilities**: Common methods for element verification, waiting, and screenshots.
- **Config Management**: Centralized configuration for URLs and credentials.

## 🛠️ Project Structure

```text
src/
├── main/
│   ├── java/
│   │   ├── base/           # Base classes for tests
│   │   │   └── BaseTest.java
│   │   ├── pages/          # Page Object classes
│   │   │   └── LoginPage.java
│   │   └── utils/          # Utility classes
│   │       ├── Config.java
│   │       ├── ExtentReportManager.java
│   │       ├── Helper.java
│   │       └── Log.java
│   └── resources/
│       └── log4j2.xml      # Log4j2 configuration
└── test/
    └── java/
        └── tests/          # Test classes
            └── SampleTest.java
```

## 📋 Prerequisites

- **Java JDK 17+**
- **Maven 3.6+**
- **Google Chrome** (and ChromeDriver managed by Selenium Manager automatically)

## ⚙️ Configuration

Update the configuration in `src/main/java/utils/Config.java`:

```java
public class Config {
    public static final String URL = "https://www.google.com";
    public static final String USERNAME = "your_username";
    public static final String PASSWORD = "your_password";
}
```

## 🏃 Running Tests

### Using Maven
To run all tests:
```bash
mvn test
```

### Using TestNG XML
To run tests using the `testng.xml` file:
```bash
mvn test -DsuiteXmlFile=testng.xml
```

## 📊 Reports

After test execution, the reports are generated in the `reports/` directory:
- `reports/ExtentReport_yyyy-MM-dd_HH-mm-ss.html`

Screenshots for failed tests are stored in the `screenshots/` directory.

## 📝 Logging

Logs are captured using Log4j2. You can find the configuration in `src/main/resources/log4j2.xml`. Logs will be printed to the console (and can be configured to be saved to a file).
