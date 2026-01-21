# Advanced Selenium Framework

![Build Status](https://img.shields.io/badge/build-passing-brightgreen)
![Java Version](https://img.shields.io/badge/java-17-blue)
![Selenium Version](https://img.shields.io/badge/selenium-4.16.1-green)

A robust, enterprise-grade test automation framework designed for scalability, reliability, and maintainability. This framework demonstrates advanced concepts suitable for modern SDET roles.

## 🛠 Tech Stack

-   **Language**: Java 17
-   **Core Library**: Selenium WebDriver 4
-   **Test Runner**: TestNG (Parallel Execution)
-   **API Testing**: RestAssured (Service Object Model)
-   **Reporting**: ExtentReports 5 (Customized UI)
-   **Logging**: Log4j2
-   **Build Tool**: Maven
-   **Containerization**: Docker & Docker Compose
-   **CI/CD**: GitHub Actions
-   **Utilities**: Lombok, Owner (Config), AssertJ (Fluent Assertions)

## 🏗 Design Patterns & Architecture

-   **Page Object Model (POM)**: Separates page structure/locators from test logic for maintainability.
-   **Fluent Interface**: Method chaining in Page Objects (e.g., `page.doX().doY()`) for readable tests.
-   **Singleton Pattern**: Used in `ExtentManager` to ensure a single report instance.
-   **ThreadLocal**: Ensures thread safety for `WebDriver` instances during parallel execution.
-   **Factory Pattern**: Used in `DriverFactory` to manage browser initialization.
-   **Service Object Model**: Applies POM concepts to API testing for reusable service wrappers.
-   **Strategy Pattern**: Implemented via `DriverFactory` to switch between browser types dynamically.

## 🚀 How to Run

### 1. Local Execution
Run all tests using Maven:
```bash
mvn clean test
```

### 2. Docker Execution
Run tests in an isolated Docker container:
```bash
docker build -t selenium-framework .
docker run selenium-framework
```

### 3. Docker Grid (Selenium Grid)
Spin up a local Selenium Grid with Chrome and Firefox nodes:
```bash
docker-compose up --build
```

### 4. CI/CD (GitHub Actions)
The project includes a `.github/workflows/maven-test.yml` file that automatically runs tests on every push or pull request to the `main` branch.

### 5. Reports Example

<img width="1800" height="944" alt="Screenshot 2026-01-21 at 22 37 03" src="https://github.com/user-attachments/assets/646ec833-c1ea-41cc-ac84-4eef37818a3e" />

<img width="1800" height="944" alt="Screenshot 2026-01-21 at 22 37 14" src="https://github.com/user-attachments/assets/c2e61a87-b4ff-4342-8677-a6000cf342eb" />

## 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.framework
│   │       ├── api (API Models, Services, Specs)
│   │       ├── config (Owner Configuration)
│   │       ├── driver (Driver Factory & Manager)
│   │       ├── pages (Page Objects)
│   │       ├── reports (Extent Reports)
│   │       └── utils (Logging, Helpers)
└── test
    ├── java
    │   └── com.framework
    │       ├── base (Base Test Setup)
    │       └── tests (UI & API Tests)
    └── resources (TestNG XML, Configs, Logs)
```

## 📝 Contact
Created by [Muhammed Yildiz](https://github.com/MuhammedYldz)
