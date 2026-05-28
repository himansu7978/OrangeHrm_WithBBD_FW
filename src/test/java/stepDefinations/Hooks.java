package stepDefinations;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.demoOrangeHRM.DriverFactory;
import org.openqa.selenium.WebDriver;
import utilitys.ConfigReader;

import java.util.Properties;

public class Hooks {
    private ConfigReader configReader;
    private Properties prop;

    @Before(order = 0)
    public void getProperty() {
        configReader = new ConfigReader();
        prop = configReader.init_prop();
    }

    @Before(order = 1)
    public void setUp() {
        // 1. Check if a browser is passed via Terminal/Maven. If not, read from config.properties
        String browserName = System.getProperty("browser", prop.getProperty("browser"));

        // 2. Initialize the thread-safe driver instance
        DriverFactory.initDriver(browserName);

        // 3. Fetch the driver and launch the target application URL
        WebDriver driver = DriverFactory.getDriver();
        driver.get(prop.getProperty("url"));
    }

    @After
    public void tearDown() {
        // Clean up and close the browser session cleanly
        DriverFactory.quitDriver();
    }
}
