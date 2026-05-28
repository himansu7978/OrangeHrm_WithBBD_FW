package org.demoOrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

        // Locators
        private final By usernameField = By.name("username");
        private final By passwordField = By.name("password");
        private final By loginButton = By.cssSelector("button[type='submit']");
        private final By errorMessage = By.className("oxd-alert-content-text");
        private final By fieldValidationError = By.className("oxd-input-group__message");

    public LoginPage(WebDriver driver) {
            super(driver);
        }

        public void login(String username, String password) {
            if (!username.isEmpty()) sendKeys(usernameField, username);
            if (!password.isEmpty()) sendKeys(passwordField, password);
            click(loginButton);
        }

        public String getErrorMessageText() {
            return getText(errorMessage);
        }

        public String getFieldValidationErrorText() {
            return getText(fieldValidationError);
        }
}
