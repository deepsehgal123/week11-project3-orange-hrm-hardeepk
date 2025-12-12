package com.orangehrmlive.demo.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;



    public class ViewSystemUsersPage {
        WebDriver driver;
// ================= Locators =====================


        @FindBy(xpath = "//h1[contains(text(),'System Users')]")
        private WebElement systemUsersHeader;


        @FindBy(id = "searchSystemUser_userName")
        private WebElement usernameField;


        @FindBy(id = "searchSystemUser_userType")
        private WebElement userRoleDropdown;


        @FindBy(id = "searchSystemUser_employeeName_empName")
        private WebElement employeeNameField;


        @FindBy(id = "searchSystemUser_status")
        private WebElement statusDropdown;


        @FindBy(id = "searchBtn")
        private WebElement searchButton;


        @FindBy(id = "resetBtn")
        private WebElement resetButton;


        @FindBy(id = "btnAdd")
        private WebElement addButton;


        @FindBy(id = "btnDelete")
        private WebElement deleteButton;


// ================= Constructor =====================


        public ViewSystemUsersPage(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);
        }


// ================= Methods (Actions) =====================


        public String getSystemUsersHeaderText() {
            return systemUsersHeader.getText();
        }


        public void enterUsername(String username) {
            usernameField.clear();
            usernameField.sendKeys(username);
        }


        public void selectUserRole(String role) {
            new Select(userRoleDropdown).selectByVisibleText(role);
        }


        public void enterEmployeeName(String employeeName) {
            employeeNameField.clear();
            employeeNameField.sendKeys(employeeName);
        }


        public void selectStatus(String status) {
            new Select(statusDropdown).selectByVisibleText(status);
        }


        public void clickSearchButton() {
            searchButton.click();
        }


        public void clickResetButton() {
            resetButton.click();
        }


        public void clickAddButton() {
            addButton.click();
        }


        public void clickDeleteButton() {
            deleteButton.click();
        }
    }