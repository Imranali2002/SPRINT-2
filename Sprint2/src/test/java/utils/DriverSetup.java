package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSetup {
	private static WebDriver driver;

	public static WebDriver getDriver(boolean headless) {
		if (PropertiesReader.get("browser").equalsIgnoreCase("chrome")) {
			if (driver == null) {
				ChromeOptions options = new ChromeOptions();

				if (headless) {
					options.addArguments("--headless=new");
				}

				// options.addArguments("--start-maximized");
				// options.addArguments("--disable-gpu");
				// options.addArguments("--disable-extensions");
				// options.addArguments("--remote-allow-origins=*");
				// options.addArguments("--no-sandbox");
				// options.addArguments("--disable-dev-shm-usage");

				driver = new ChromeDriver(options);
			}
			return driver;
		}
		return null;
	}

	public static void quitDriver() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
