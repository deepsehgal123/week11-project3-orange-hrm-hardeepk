package com.orangehrmlive.demo.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
    private final WebDriver driver;

// ================= Locators =====================


    @FindBy(xpath = "//h1[contains(text(),'Dashboard')]")
    private WebElement dashboardHeader;


// ================= Constructor =====================


    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


// ================= Methods =====================


    public String getDashboardHeaderText() {
        return dashboardHeader.getText();
    }
}

