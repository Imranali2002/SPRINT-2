package base;

import io.cucumber.java.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

import utils.DriverSetup;
import utils.PropertiesReader;

public class CucumberHooks {

    public static WebDriver driver;
    private static final Logger logger = LogManager.getLogger(CucumberHooks.class);

    private String currentStep = "";

    @Before
    public void setUp(Scenario scenario) {
        logger.info("===== SCENARIO START =====");
        logger.info("Scenario: {}", scenario.getName());

        boolean isHeadless = PropertiesReader.getBoolean("headless");
        driver = DriverSetup.getDriver(isHeadless);
        logger.info("WebDriver initialized. Headless = {}", isHeadless);
    }

    @BeforeStep
    public void beforeStep(Scenario scenario) {
        currentStep = getCallingStep();
        logger.debug("Step started: {}", currentStep);
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        String status = scenario.isFailed() ? "FAILED" : "PASSED";
        logger.debug("Step finished: {} - {}", currentStep, status);
    }

    @After
    public void tearDown(Scenario scenario) {
        logger.info("Scenario ended: {}", scenario.getName());
        logger.info("Final Status   : {}", scenario.getStatus());

        if (scenario.isFailed()) {
            logger.warn("Scenario failed. Capturing screenshot...");
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
                logger.info("Screenshot attached.");
            } catch (Exception e) {
                logger.error("Error capturing screenshot: {}", e.getMessage());
            }
        }

        DriverSetup.quitDriver();
        logger.info("WebDriver session closed.");
        logger.info("===== SCENARIO END =====\n");
    }

    // Attempts to get the step definition name from the stack trace
    private String getCallingStep() {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        for (StackTraceElement element : stack) {
            if (element.getClassName().contains("stepdefinitions") ||
                element.getClassName().contains("steps")) {
                return element.getMethodName().replace("_", " ");
            }
        }
        return "Unknown Step";
    }
}
