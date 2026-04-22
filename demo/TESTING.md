# Login Page Testing with Selenium + TestNG

## What's Created:

### 1. **Login Page (index.html)**
A simple, styled login form with:
- Username field (id: `username`)
- Password field (id: `password`)
- Login button (id: `loginBtn`)
- Responsive design with gradient background
- Form validation (required fields)

### 2. **Maven Dependencies Added (pom.xml)**
- **Selenium**: For browser automation
- **TestNG**: For test framework
- **WebDriverManager**: For automatic ChromeDriver management

### 3. **Test Class (LoginPageTest.java)**
A comprehensive test suite with 7 test cases:
- `testLoginPageLoads()` - Verifies page loads correctly
- `testUsernameFieldExists()` - Checks username field presence
- `testPasswordFieldExists()` - Checks password field and type
- `testLoginButtonExists()` - Verifies login button
- `testFormSubmission()` - Tests entering credentials
- `testUsernameFieldIsRequired()` - Validates required attribute
- `testPasswordFieldIsRequired()` - Validates required attribute

### 4. **TestNG Configuration (testng.xml)**
Configuration file to run tests with TestNG

## How to Run Tests:

### Option 1: Using Maven (Recommended)
```bash
cd demo
mvn test
```

### Option 2: Using Maven with specific test file
```bash
mvn test -Dtest=LoginPageTest
```

### Option 3: Run from IDE
Right-click on LoginPageTest.java → Run as TestNG Test

### Option 4: Using TestNG directly
```bash
mvn -Dtest=LoginPageTest#testLoginPageLoads test
```

## Requirements:
- Java 17+
- Maven
- Chrome/Chromium browser installed
- WebDriver will be automatically downloaded by WebDriverManager

## Notes:
- The test currently uses a local file path for the login page
- For production, update the `LOGIN_PAGE_URL` to point to your running server
- Tests are simple and easy to understand for beginners
- All tests are independent and can run in any order
