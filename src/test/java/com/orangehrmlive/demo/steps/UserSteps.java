package com.orangehrmlive.demo.steps;

import com.orangehrmlive.demo.Pages.AddUserPage;
import com.orangehrmlive.demo.Pages.AdminPage;
import com.orangehrmlive.demo.Pages.LoginPage;
import com.orangehrmlive.demo.browserfactory.ManageBrowser;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class UserSteps {

    WebDriver driver = ManageBrowser.startBrowser();
    LoginPage loginPage = new LoginPage(driver);
    AdminPage adminPage = new AdminPage(driver);
    AddUserPage addUserPage = new AddUserPage(driver);

    String createdUsername = "";

    // ================= Users Scenarios =================

    @Given("Login to Application")
    public void loginToApplication() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        loginPage.loginAsAdmin();
    }

    @When("Click on the {string} Tab")
    public void clickOnTab(String tabName) {
        if(tabName.equalsIgnoreCase("Admin")) {
            adminPage.clickAdminTab();
        }
    }

    @Then("Verify {string} Text")
    public void verifyText(String expectedText) {
        Assert.assertEquals(adminPage.getSystemUsersText(), expectedText);
    }

    @When("Click on the Add button")
    public void clickOnAddButton() {
        adminPage.clickAddButton();
    }

    @Then("Verify Add User Text")
    public void verifyAddUserText() {
        Assert.assertEquals(addUserPage.getAddUserText(), "Add User");
    }

    @When("Select User Role {string}")
    public void selectUserRole(String role) {
        addUserPage.selectUserRoleAdmin();
    }

    @When("Enter the Employee Name {string}")
    public void enterEmployeeName(String name) {
        addUserPage.enterEmployeeName(name);
    }

    @When("Enter the Username")
    public void enterUsername() {
        createdUsername = "User" + System.currentTimeMillis();
        addUserPage.enterUsername(createdUsername);
    }

    @When("Select the status {string}")
    public void selectStatus(String status) {
        addUserPage.selectStatusDisabled();
    }

    @When("Enter password")
    public void enterPassword() {
        addUserPage.enterPassword("Pass1234!");
    }

    @When("Enter the Confirm Password")
    public void enterConfirmPassword() {
        addUserPage.enterConfirmPassword("Pass1234!");
    }

    @When("Click on the Save Button")
    public void clickSaveButton() {
        addUserPage.clickSave();
    }

    @Then("verify message Successfully Saved")
    public void verifyMessageSuccessfullySaved() {
        Assert.assertEquals(addUserPage.getSuccessMessage(), "Successfully Saved");
    }

    @When("Enter the Username")
    public void enterCreatedUsername() {
        addUserPage.enterUsername(createdUsername);
    }

    @When("Select User Role")
    public void selectUserRoleForSearch() {
        addUserPage.selectUserRoleAdmin();
    }

    @When("Select Status")
    public void selectStatusForSearch() {
        addUserPage.selectStatusDisabled();
    }

    @When("Click on the Search Button")
    public void clickSearchButton() {
        adminPage.searchButton.click();
    }

    @Then("Verify the User should be in the Result list")
    public void verifyUserInResultList() {
        Assert.assertTrue(adminPage.isUserDisplayed(createdUsername));
    }

    @When("Click on Check box")
    public void clickUserCheckbox() {
        adminPage.selectUserCheckbox(createdUsername);
    }

    @When("Click on Delete Button")
    public void clickDeleteButton() {
        adminPage.deleteButton.click();
    }

    @When("Popup will display")
    public void popupDisplay() {
        // Optional: wait for popup
    }

    @When("Click on the Ok Button on the Popup")
    public void confirmDelete() {
        adminPage.confirmDelete.click();
    }

    @Then("verify message Successfully Deleted")
    public void verifyMessageSuccessfullyDeleted() {
        Assert.assertEquals(adminPage.getSuccessMessage(), "Successfully Deleted");
    }

    @When("Enter the Username {string}")
    public void enterUsernameData(String username) {
        addUserPage.enterUsername(username);
    }

    @When("Select the User Role {string}")
    public void selectUserRoleData(String role) {
        addUserPage.selectUserRoleAdmin(); // Adjust if dynamic
    }

    @When("Enter EmployeeName {string}")
    public void enterEmployeeNameData(String employeeName) {
        addUserPage.enterEmployeeName(employeeName);
    }

    @When("Select Satatus {string}")
    public void selectStatusData(String status) {
        addUserPage.selectStatusDisabled(); // Adjust if dynamic
    }

    @Then("verify message {string}")
    public void verifyMessageRecordFound(String message) {
        Assert.assertEquals(adminPage.getRecordsFoundText(), message);
    }

    @Then("Verify username {string}")
    public void verifyUsernameInResult(String username) {
        Assert.assertTrue(adminPage.isUserDisplayed(username));
    }

    @When("Click on the Reset Tab")
    public void clickResetTab() {
        adminPage.resetButton.click();
    }
}