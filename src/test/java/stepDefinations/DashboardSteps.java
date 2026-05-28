package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.demoOrangeHRM.BasePage;
import org.demoOrangeHRM.DashboardPage;
import org.demoOrangeHRM.DriverFactory;
import org.demoOrangeHRM.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class DashboardSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("the user is logged into the dashboard as an admin")
    public void the_user_is_logged_into_the_dashboard_as_an_admin() {
        // Initialize the login page using the active driver session
        loginPage = new LoginPage(DriverFactory.getDriver());

        // Use your existing login page methods to bypass the login screen
        loginPage.login("Admin", "admin123");

        // Initialize dashboard page and assert the user landed on the correct page
        dashboardPage = new DashboardPage(DriverFactory.getDriver());
        Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("/dashboard"),
                "Prerequisite failed: User could not log into the dashboard.");
    }

    @When("the user verifies the presence of the dashboard title")
    public void the_user_verifies_the_presence_of_the_dashboard_title() {
        // Capture and store the text from the top bar header component
        String headerTitle = dashboardPage.getHeaderTitle();
        Assert.assertEquals(headerTitle, "Dashboard", "Dashboard header is incorrect or missing.");
    }

    @Then("the dashboard page elements should load properly")
    public void the_dashboard_page_elements_should_load_properly() {
        // General verification wrapper ensuring page stability
        Assert.assertTrue(DriverFactory.getDriver().getTitle().contains("OrangeHRM"),
                "Page title verification failed.");
    }
}

