package stepDefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.demoOrangeHRM.DashboardPage;
import org.demoOrangeHRM.DriverFactory;
import org.demoOrangeHRM.LoginPage;
import org.testng.Assert;

public class LoginSteps {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("the user navigates to the OrangeHRM login page")
    public void theUserNavigatesToTheOrangeHRMLoginPage() {
            // Driver initialization and navigation are handled automatically via Hooks.java
            loginPage = new LoginPage(DriverFactory.getDriver());

    }


    @When("the user submits valid administrative credentials")
    public void theUserSubmitsValidAdministrativeCredentials() {
            loginPage.login("Admin", "admin123");
        }


    @Then("they should be redirected to the main dashboard")
    public void theyShouldBeRedirectedToTheMainDashboard() {
        dashboardPage = new DashboardPage(DriverFactory.getDriver());
        Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("/dashboard"));
    }


    @And("the dashboard header should be displayed clearly")
    public void theDashboardHeaderShouldBeDisplayedClearly() {

        Assert.assertEquals(dashboardPage.getHeaderTitle(), "Dashboard");
    }

    @When("the user attempts to sign in with username {string} and password {string}")
    public void theUserAttemptsToSignInWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("an error message displaying {string} should appear")
    public void anErrorMessageDisplayingShouldAppear(String expectedError) {
        if (expectedError.equals("Invalid credentials")) {
            Assert.assertEquals(loginPage.getErrorMessageText(), expectedError);
        } else if (expectedError.equals("Required")) {
            Assert.assertEquals(loginPage.getFieldValidationErrorText(), expectedError);
        }
    }

    @And("the user remains on the login interface")
    public void theUserRemainsOnTheLoginInterface() {

        Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("/login"));
    }
}
