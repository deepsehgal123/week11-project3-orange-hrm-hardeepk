package com.orangehrmlive.demo.steps;

import com.orangehrmlive.demo.Pages.LoginPage;
import com.orangehrmlive.demo.browserfactory.ManageBrowser;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    WebDriver driver = ManageBrowser.startBrowser();
    LoginPage loginPage = new LoginPage(driver);

    // ================= Login Scenarios =================

    @Given("Login To The application")
    public void loginToApplication() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        // You can optionally call loginPage.loginAsAdmin();
    }

    @When("Enter the Username")
    public void enterUsername() {
        loginPage.enterUsername("Admin");
    }

    @When("Enter the password")
    public void enterPassword() {
        loginPage.enterPassword("admin123");
    }

    @When("Click on the Login Button")
    public void clickLoginButton() {
        loginPage.clickLogin();
    }

    @Then("Verify Welcome Message")
    public void verifyWelcomeMessage() {
        Assert.assertTrue(loginPage.getWelcomeMessage().contains("Welcome"));
        driver.quit();
    }

    @Then("Verify Logo is Displayed")
    public void verifyLogoIsDisplayed() {
        Assert.assertTrue(loginPage.isLogoDisplayed());
        driver.quit();
    }

    @When("Click on the User Profile logo")
    public void clickUserProfileLogo() {
        loginPage.clickUserProfile();
    }

    @When("Mouse hover on Logout and click")
    public void logout() {
        loginPage.clickLogout();
    }

    @Then("Verify the text Login Panel is displayed")
    public void verifyLoginPanelText() {
        Assert.assertEquals(loginPage.getLoginPanelText(), "Login Panel");
        driver.quit();
    }

    @When("Enter username {string}")
    public void enterUsernameWithData(String username) {
        loginPage.enterUsername(username);
    }

    @When("Enter password {string}")
    public void enterPasswordWithData(String password) {
        loginPage.enterPassword(password);
    }

    @Then("Verify Error message {string}")
    public void verifyErrorMessage(String errorMessage) {
        Assert.assertEquals(loginPage.getErrorMessage(), errorMessage);
        driver.quit();
    }
}