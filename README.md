# pspilotframe
# Selenium Test Automation Framework (Java + Maven + TestNG + Log4j + Lombok)
A modular and scalable Selenium test automation framework built using Java, Maven, TestNG, Page Object Model (POM), and integrated with Log4j for logging.
Designed for easy cross-platform compatibility with dynamic WebDriver management and reusable page classes.

# Tech Stack
- Java 11+
- Selenium WebDriver
- TestNG
- Maven
- Lombok
- Log4j2
- ExtentReports
- WebDriverManager (for auto driver setup)

# Features
- Cross-platform support (Mac & Windows Chromedriver handling)
- Page Object Model (POM) design pattern
- Logging with Log4j2
- Dynamic WebDriver initialization with '@BeforeMethod'
- Clean and scalable test structure
- Support for relative driver paths (no need to reconfigure on new machines)
- Unified UI + API Testing
  You can write tests that combine UI and API validation:


------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Getting Started

1. Clone the repo 
   git clone git@github.com-nvvk:nishantvvk/pspilotframe.git
   cd pspilotframe

2. Install dependencies
   mvn clean install

3. Run Tests
   mvn test

# Drivers
Chromedriver and geckodriver binaries are stored in:
resources/driver/mac/chromedriver
resources/driver/mac/geckodriver

resources/driver/windows/chromedriver.exe
resources/driver/windows/geckodriver.exe

# BaseClass automatically detects the OS and sets the correct chromedriver
String os = System.getProperty("os.name").toLowerCase();
if (os.contains("win")) {
driverPath = "resources/driver/windows/chromedriver.exe";
} else {
driverPath = "resources/driver/mac/chromedriver";
}
For Mac/Linux: Executable permissions are applied at runtime using setExecutable(true).

# Log4j Logging
Configured via resources/log4j2.xml
Use logger.info(), logger.debug() in test/page/helper classes
Example:
private static final Logger logger = LogManager.getLogger(LoginPage.class);
logger.info("Login successful");

# ExtentReports Reporting
ExtentReports generates detailed interactive HTML reports with:
Test names and statuses
Screenshots on failure
Test metadata

- Reports Location
  /reports/extent/extent-report.html

# Sample Test Usage
public class PSourceRegressionTest extends BaseClass {
@Test
public void testAddEmployee() {
loginPage.login("admin", "pass");
employeePage.addEmployee("NV", "VVK");
Assert.assertTrue(employeePage.getSuccessMessage().isDisplayed());
}
}

# Known issue
cannot find symbol getDashboardPageTitle()
If you're using Lombok's @Getter, make sure it's imported and compiled properly:
@Getter
private final WebElement dashboardPageTitle;

# Run specific test class
mvn test -Dtest=PSourceRegressionTest

# Force clean and rebuild
mvn clean install -U

Contact
Author: Nishant Vivek
GitHub: @nishantvvk
