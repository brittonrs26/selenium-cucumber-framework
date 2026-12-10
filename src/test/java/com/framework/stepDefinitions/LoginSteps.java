package com.framework.stepDefinitions;

import com.framework.pages.LoginPage;
import com.framework.utils.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;

    @Before(order = 20000)
    public void setUpSteps(){

        this.driver = DriverFactory.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage = new LoginPage(DriverFactory.getDriver());
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the user should be redirected to the inventory dashboard")
    public void theUserShouldBeRedirectedToTheInventoryDashboard() {
        Assert.assertTrue(loginPage.isInventoryDisplayed(), "Inventory dashboard was not displayed after login.");
    }

    @Then("an error message containing {string} should be displayed")
    public void anErrorMessageContainingShouldBeDisplayed(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedError),
                "Expected error to contain: [" + expectedError + "] but found: [" + actualError + "]");
    }
}
