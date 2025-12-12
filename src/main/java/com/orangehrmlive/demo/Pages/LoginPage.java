package com.orangehrmlive.demo.Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    // ================= Locators =====================
    @FindBy(id = "txtUsername")
    private WebElement usernameField;

    @FindBy(id = "txtPassword")
    private WebElement passwordField;

    @FindBy(id = "btnLogin")
    private WebElement loginButton;

    @FindBy(id = "logInPanelHeading")
    private WebElement loginPanelText;

    @FindBy(id = "spanMessage")
    private WebElement errorMessage;

    @FindBy(xpath = "//a[@id='welcome']")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//img[@alt='OrangeHRM']")
    private WebElement logo;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logout;

    @FindBy(xpath = "//a[@id='welcome']")
    private WebElement userProfile;

    // ================= Constructor =====================
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ================= Methods (Actions) =====================

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public String getLoginPanelText() {
        return loginPanelText.getText();
    }

    public void loginAsAdmin() {
        enterUsername("Admin");
        enterPassword("admin123");
        clickLogin();
    }

    public String getWelcomeMessage() {
        return welcomeMessage.getText();
    }

    public boolean isLogoDisplayed() {
        return logo.isDisplayed();
    }

    public void clickUserProfile() {
        userProfile.click();
    }

    public void clickLogout() {
        logout.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}