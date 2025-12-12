package com.orangehrmlive.demo.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddUserPage {

    private final WebDriver driver;

    // ================= Locators =====================
    @FindBy(id = "systemUser_userType")
    private WebElement userRoleDropdown;

    @FindBy(id = "systemUser_employeeName_empName")
    private WebElement employeeNameField;

    @FindBy(id = "systemUser_userName")
    private WebElement usernameField;

    @FindBy(id = "systemUser_status")
    private WebElement statusDropdown;

    @FindBy(id = "systemUser_password")
    private WebElement passwordField;

    @FindBy(id = "systemUser_confirmPassword")
    private WebElement confirmPasswordField;

    @FindBy(id = "btnSave")
    private WebElement saveButton;

    @FindBy(id = "btnCancel")
    private WebElement cancelButton;

    @FindBy(xpath = "//h1[contains(text(),'Add User')]")
    private WebElement addUserHeader;

    @FindBy(xpath = "//div[contains(text(),'Successfully Saved')]")
    private WebElement successMessage;

    // ================= Constructor =====================
    public AddUserPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ================= Methods (Actions) =====================
    public String getAddUserHeaderText() {
        return addUserHeader.getText();
    }

    public void selectUserRole(String role) {
        new Select(userRoleDropdown).selectByVisibleText(role);
    }

    public void enterEmployeeName(String employeeName) {
        employeeNameField.clear();
        employeeNameField.sendKeys(employeeName);
    }

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void selectStatus(String status) {
        new Select(statusDropdown).selectByVisibleText(status);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        confirmPasswordField.clear();
        confirmPasswordField.sendKeys(confirmPassword);
    }

    public void clickSaveButton() {
        saveButton.click();
    }

    public void clickCancelButton() {
        cancelButton.click();
    }

    // ========== Convenience Methods ==========

    public void selectUserRoleAdmin() {
        selectUserRole("Admin");
    }

    public void selectStatusDisabled() {
        selectStatus("Disabled");
    }

    public void clickSave() {
        clickSaveButton();
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }

    // ========== Fixed Method =================
    public String getAddUserText() {
        // Return the header text for "Add User" page
        return addUserHeader.getText();
    }
}