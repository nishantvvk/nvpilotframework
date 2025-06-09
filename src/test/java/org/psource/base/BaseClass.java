package org.psource.base;

import com.aventstack.extentreports.ExtentReports;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.psource.constants.BaseConstant;
import org.psource.pages.*;
import org.psource.utils.LoggerClass;
import org.psource.utils.ReportManager;
import org.psource.utils.TestBaseHelper;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.net.URL;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@Parameters({"browser"})
@Listeners({org.psource.listener.TestLoggerListener.class, org.psource.listener.ExTestListener.class})
public class BaseClass {
    protected WebDriver driver;
    protected LoginPage loginPage;
    protected AddEmployeePage employeePage;
    protected EnrollmentPage enrollmentPage;
    protected TestBaseHelper testBaseHelper;
    protected AddDependentPage addDependentPage;
    protected SelectPlanPage selectPlanPage;
    protected static ExtentReports extent;
    private static final Logger logger = LoggerClass.getLogger(AddEmployeePage.class);

    static {
        LoggerClass.setupLoggerWithTimestamp();
        Configurator.initialize(null, "src/main/resources/log4j2.xml");
        extent = ReportManager.createInstance();
    }

    public void setUp(@Optional("chrome") String browser) {
        if (browser == null || browser.isEmpty()) {
            browser = "chrome";
        }
        logger.info("Selected browser: " + browser);
        try {
            //This is created to detect which OS the evaluator is running this framework on
            String os = System.getProperty("os.name").toLowerCase();
            String driverDirectory;
            String driverName;

            String downloadPath = System.getProperty("user.dir") + "/output/downloads";
            new File(downloadPath).mkdirs();

            if (browser.equalsIgnoreCase("chrome")) {
                if (os.contains("win")) {
                    driverDirectory = "windows";
                    driverName = "chromedriver.exe";
                } else if (os.contains("mac")) {
                    driverDirectory = "macOS";
                    driverName = "chromedriver";
                } else {
                    throw new RuntimeException("Unsupported OS for Chrome: " + os);
                }

                String driverPathInResources = "drivers/" + driverDirectory + "/" + driverName;
                logger.info("Chrome Driver path: " + driverPathInResources);
                URL resource = getClass().getClassLoader().getResource(driverPathInResources);
                if (resource == null) {
                    throw new RuntimeException("ChromeDriver was not found in: " + driverPathInResources);
                }
                File driverFile = Paths.get(resource.toURI()).toFile();
                if (!os.contains("win")) {
                    if (!driverFile.setExecutable(true)) {
                       logger.warn("Warning: Could not set executable permission on chromedriver");
                    }
                }
                System.setProperty("webdriver.chrome.driver", driverFile.getAbsolutePath());

                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-popup-blocking");
                options.addArguments("--disable-notifications");
                options.addArguments("--disable-infobars");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--remote-allow-origins=*");
                options.addArguments("--disable-blink-features=AutomationControlled");

                Map<String, Object> prefs = new HashMap<>();
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);
                prefs.put("autofill.profile_enabled", false);
                prefs.put("download.default_directory", downloadPath);
                prefs.put("download.prompt_for_download", false);
                prefs.put("safebrowsing.enabled", true);
                options.setExperimentalOption("prefs", prefs);

                driver = new ChromeDriver(options);

            } else if (browser.equalsIgnoreCase("firefox")) {
                if (os.contains("win")) {
                    driverDirectory = "windows";
                    driverName = "geckodriver.exe";
                } else if (os.contains("mac")) {
                    driverDirectory = "macOS";
                    driverName = "geckodriver";
                } else {
                    throw new RuntimeException("Unsupported OS for Firefox: " + os);
                }

                String driverPathInResources = "drivers/" + driverDirectory + "/" + driverName;
                logger.info("Selected firefox driver: " + driverPathInResources);
                URL resource = getClass().getClassLoader().getResource(driverPathInResources);
                if (resource == null) {
                    throw new RuntimeException("GeckoDriver was not found in: " + driverPathInResources);
                }
                File driverFile = Paths.get(resource.toURI()).toFile();
                if (!os.contains("win")) {
                    if (!driverFile.setExecutable(true)) {
                        logger.warn("Warning: Could not set executable permission on geckodriver");
                    }
                }
                System.setProperty("webdriver.gecko.driver", driverFile.getAbsolutePath());

                FirefoxOptions options = new FirefoxOptions();
                options.addPreference("dom.webnotifications.enabled", false);
                options.addPreference("browser.download.folderList", 2);
                options.addPreference("browser.download.dir", System.getProperty("java.io.tmpdir"));
                options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf");
                options.addPreference("browser.download.folderList", 2);
                options.addPreference("browser.download.dir", downloadPath);
                options.addPreference("browser.helperApps.neverAsk.saveToDisk",
                        "application/pdf,application/octet-stream,text/csv,image/png");


                driver = new FirefoxDriver(options);

            } else {
                throw new RuntimeException("Unsupported browser: " + browser);
            }

            loginPage           = new LoginPage(driver);
            testBaseHelper      = new TestBaseHelper(driver);
            employeePage        = new AddEmployeePage(driver);
            enrollmentPage      = new EnrollmentPage(driver);
            addDependentPage    = new AddDependentPage(driver);
            selectPlanPage      = new SelectPlanPage(driver);
            driver.manage().window().maximize();
            logger.info("Driver was initialized");
            logger.info("Login page was initialized with base URL "+BaseConstant.BASE_URL);
            driver.get(BaseConstant.BASE_URL);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize WebDriver ", e);
        }

    }

    public void tearDown() {
        if (driver != null) {
            driver.close();
            driver.quit();
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        extent.flush();
        String reportPath = System.getProperty("dynamic.report.name");
        String reportUrl = "file:///" + reportPath.replace("\\", "/");

        logger.info("\n==========================");
        logger.info("✅ Test Execution Complete");
        logger.info("==========================");
        logger.info("🔗 Report: file:///" + reportPath.replace("\\", "/"));
    }

}
