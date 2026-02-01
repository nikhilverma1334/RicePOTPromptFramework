# Salesforce Automation Framework

Enterprise-level Selenium automation framework built with Java, Maven, and TestNG for Salesforce login page validation.

## Tech Stack
- **Language:** Java 11+
- **Automation:** Selenium 4.x
- **Test Runner:** TestNG
- **Dependency Management:** Maven
- **Design Pattern:** Page Object Model (POM) with PageFactory
- **Locator Strategy:** 100% XPath

## Key Features
- **Strict Locator Strategy**: Uses only XPath for all element identification as per enterprise standards.
- **Robust Exception Handling**: Implemented custom try-catch blocks with high-grade logging within the Page Object.
- **Dynamic Synchronization**: Employs `WebDriverWait` for all critical UI interactions to handle asynchronous loading.
- **Separation of Concerns**: Logic is separated into Base Setup, Page Objects, and Test Scripts.

## Testing Coverage
1. **Valid Login**: Verified successful authentication and navigation flow.
2. **Invalid Login**: Validated error message display for incorrect credentials and empty fields.

## How to Run
```bash
mvn clean compile
mvn test
```
