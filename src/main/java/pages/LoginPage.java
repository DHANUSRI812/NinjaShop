package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By myAccount = By.xpath("//span[text()='My Account']");
    By loginLink = By.linkText("Login");
    By emailField = By.id("input-email");
    By passwordField = By.id("input-password");
    By loginButton = By.xpath("//input[@value='Login']");
    By warningMessage = By.cssSelector(".alert-danger");

    // Open Login Page
    public void openLoginPage() {

        click(myAccount);
        click(loginLink);
    }

    // Login Method
    public void login(String email, String password) {

        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
    }

    // Success Validation
    public boolean isLoginSuccessful() {

        return driver.getTitle().contains("My Account");
    }

    // Error Message
    public String getErrorMessage() {

        return getText(warningMessage);
    }

    // Error Display Validation
    public boolean isLoginErrorDisplayed() {

        return isDisplayed(warningMessage);
    }
}