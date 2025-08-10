## Demo Web Shop E2E Automation

Java + Selenium + TestNG + Allure reporting with Page Object Model for `https://demowebshop.tricentis.com/`.

### Tech stack
- Java 17, Maven
- Selenium 4 (WebDriver)
- TestNG (test runner and groups)
- Allure (reporting)
- WebDriverManager (driver binaries)

### Project structure
```
demowebshop-tests/
├── pom.xml
├── testng.xml
├── src
│   ├── main/java/com/kibo/automation/
│   │   ├── framework/ (DriverManager, ConfigManager, AllureUtils)
│   │   └── pages/ (BasePage, LandingPage, LoginPage, HomePage, ProductPage, CartPage, CheckoutPage)
│   └── test/java/com/kibo/automation/tests/ (LoginTest, SearchAndSelectProductTest, AddToCartAndBuyNowTest)
│   └── test/resources/config.properties
└── README.md
```

### Prerequisites
- Java 17+, Maven 3.9+
- Google Chrome installed
- Allure commandline
  - macOS: `brew install allure`

### Configuration
Edit credentials and base URL in:
`src/test/resources/config.properties`
```
baseUrl=https://demowebshop.tricentis.com/
username=qa.user123@mailinator.com
password=Engineer@09876
```

### Run tests
- All tests:
```bash
mvn clean test
```
- Headless mode:
```bash
mvn -Dheadless=true clean test
```
- By TestNG groups:
```bash
mvn clean test -Dgroups="login"
mvn clean test -Dgroups="search"
mvn clean test -Dgroups="cart,checkout"
```

### Allure report
Generate and open the report after a test run:
```bash
allure serve target/allure-results
```
Or build static HTML:
```bash
mvn allure:report
allure open target/site/allure-maven-plugin
```

### Framework notes
- Page Object Model with `BasePage` supplying explicit waits and actions.
- Every action (click/type/step) is wrapped as an Allure step, with an attached screenshot.
- On test teardown, a final page screenshot is attached. Failure also attaches a screenshot.

### Troubleshooting
- If you see “allure-results does not exist”, ensure you ran tests first and use the path `target/allure-results`.
- CDP warnings about versions can be ignored; WebDriverManager manages chromedriver.
- To change browser/run headless: use `-Dheadless=true` or set `HEADLESS=true` env/system property.

