# API Automation Testing - ReqRes API

API Automation Framework menggunakan Rest Assured dan TestNG untuk melakukan pengujian endpoint REST API pada ReqRes.

## Tech Stack

- Java 17
- Rest Assured
- TestNG
- Gradle
- ExtentReports

---

## Project Structure

```text
src
├── main
│   └── java
│       └── utils
│
└── test
    ├── java
    │   ├── listeners
    │   ├── tests
    │   └── base
    │
    └── resources
        ├── config.properties
        └── testng.xml
```

---

## Features

- REST API Automation using Rest Assured
- Positive and Negative Test Cases
- Reusable Base Test Configuration
- Dynamic Configuration via Properties File
- ExtentReports Integration
- TestNG Listener Support
- Externalized Test Data

---

## Test Scenarios

### Get Existing User

**Endpoint**

```http
GET /api/users/{id}
```

**Validations**

- Status code is 200
- User ID matches request
- Email is returned correctly

### Get Non-Existing User

**Endpoint**

```http
GET /api/users/{id}
```

**Validations**

- Status code is 404
- Empty response body

### Get Users with Pagination

**Endpoint**

```http
GET /api/users?page=2
```

**Validations**

- Status code is 200
- Correct page number
- User list is returned
- Response structure is valid

---

## Configuration

Create:

```text
src/test/resources/config.properties
```

Example:

```properties
BASE_URL=https://reqres.in
API_KEY=your_api_key
USER_ID=2
INVALID_USER_ID=23
```

> `config.properties` is excluded from Git using `.gitignore`.

---

## Run Tests

Run all tests:

```bash
./gradlew test
```

Run a specific test:

```bash
./gradlew test --tests GetUserTest
```

---

## Test Report

After execution, ExtentReports will be generated automatically:

```text
reports/ExtentReport.html
```

The report includes:

- Pass / Fail Status
- Execution Logs
- Request & Response Details
- Test Execution Summary

---

## Design Principles

- Page Object / Service Layer Separation
- Reusable Request Specification
- Externalized Configuration
- Maintainable Test Structure
- No Hardcoded Test Data

---

## Author

Created as part of a QA Automation learning project to demonstrate API testing using Rest Assured and TestNG.