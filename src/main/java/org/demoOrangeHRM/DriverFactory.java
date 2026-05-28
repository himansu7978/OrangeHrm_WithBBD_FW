package org.demoOrangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    /**
     * Initializes the WebDriver based on the given browser name using a switch-case block.
     * @param browser The name of the browser (e.g., "chrome", "firefox", "edge", "safari")
     * @return The initialized WebDriver instance
     */
    public static WebDriver initDriver(String browser) {
        WebDriver driver;

        // Normalize string to avoid case-sensitivity issues
        switch (browser.toLowerCase().trim()) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
            case "gecko":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            case "safari":
                driver = new SafariDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: '" + browser +
                        "'. Please choose chrome, firefox, edge, or safari.");
        }

        // Apply common configurations to the selected driver instance
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Save the instance inside ThreadLocal for thread safety
        tlDriver.set(driver);
        return getDriver();
    }

    public static synchronized WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void quitDriver() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }
}
