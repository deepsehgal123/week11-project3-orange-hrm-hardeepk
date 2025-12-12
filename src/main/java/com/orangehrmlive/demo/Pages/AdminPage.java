package com.orangehrmlive.demo.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;


public class AdminPage {
    private final WebDriver driver;

    // ================= Locators =====================
    @FindBy(id = "menu_admin_viewAdminModule")
    private WebElement adminTab;

    @FindBy(xpath = "//h1[text()='System Users']")
    private WebElement systemUsersHeader;

    @FindBy(id = "btnAdd")
    private WebElement addButton;

    @FindBy(id = "searchBtn")
    public WebElement searchButton;

    @FindBy(id = "btnDelete")
    public WebElement deleteButton;

    @FindBy(id = "dialogDeleteBtn")
    public WebElement confirmDelete;

    @FindBy(id = "resetBtn")
    public WebElement resetButton;

    @FindBy(id = "resultTable")
    private WebElement resultTable;

    @FindBy(xpath = "//div[contains(text(),'Successfully Deleted')]")
    private WebElement successMessage;

    @FindBy(xpath = "//div[contains(text(),'Record Found')]")
    private WebElement recordsFoundMessage;

    // ================= Constructor =====================
    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ================= Methods (Actions) =====================

    public void clickAdminTab() {
        adminTab.click();
    }

    public String getSystemUsersText() {
        return systemUsersHeader.getText();
    }

    public void clickAddButton() {
        addButton.click();
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public void clickDeleteButton() {
        deleteButton.click();
    }

    public void clickConfirmDelete() {
        confirmDelete.click();
    }

    public void clickResetButton() {
        resetButton.click();
    }

    public boolean isUserDisplayed(String username) {
        List<WebElement> rows = resultTable.findElements(By.xpath(".//tr"));
        for (WebElement row : rows) {
            WebElement cell = row.findElement(By.xpath(".//td[2]")); // Assuming 2nd column is Username
            if (cell.getText().equals(username)) {
                return true;
            }
        }
        return false;
    }

    public void selectUserCheckbox(String username) {
        List<WebElement> rows = resultTable.findElements(By.xpath(".//tr"));
        for (WebElement row : rows) {
            WebElement cell = row.findElement(By.xpath(".//td[2]")); // 2nd column = username
            if (cell.getText().equals(username)) {
                WebElement checkbox = row.findElement(By.xpath(".//td[1]/input")); // 1st column = checkbox
                checkbox.click();
                break;
            }
        }
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }

    public String getRecordsFoundText() {
        return recordsFoundMessage.getText();
    }
}