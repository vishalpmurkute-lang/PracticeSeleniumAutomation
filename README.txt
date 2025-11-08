PracticeSeleniumAutomation - Quick Start
=======================================

Import steps (Eclipse):
1. File -> Import -> Existing Maven Projects -> select the unzipped folder
2. Wait for Maven to download dependencies
3. Run tests:
   - Run TestRunner (right-click -> Run As -> TestNG Test)
   - Or run specific feature via ApiTestRunner

Notes:
- WebDriverManager is used to auto-download ChromeDriver.
- Java 17 required.
- ExtentReport generated at target/ExtentReport.html
- Cucumber report at target/cucumber-reports.html
- To run Allure, install allure commandline and run: mvn clean test allure:serve
