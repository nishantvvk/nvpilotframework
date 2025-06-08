package org.psource.pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Wait;
import org.psource.utils.WaitUtils;

@Getter
public class LoginPage {
    private final WebDriver driver;

    private final By usernameTextbox     = By.id("user_name");
    private final By passwordTextbox     = By.id("password");
    private final By loginButton         = By.id("logon_submit");
    private final By needHelpLink        = By.id("need_help_link");
    private final By viewPasswordButton  = By.id("passwordToggle");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickUsernameLoginPage() {
        driver.findElement(usernameTextbox).click();
    }

    public void enterUsernameLoginPage(String username) {
        driver.findElement(usernameTextbox).sendKeys(username);
    }

    public void clickPasswordLoginPage() {
        driver.findElement(passwordTextbox).click();
    }

    public void enterPasswordLoginPage(String password) {
        driver.findElement(passwordTextbox).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void clickViewPasswordButton() {
        driver.findElement(viewPasswordButton).click();
    }

    public void clickNeedHelpLink() {
        driver.findElement(needHelpLink).click();
    }

    public void loginPSPortal(String username, String password) {
        clickUsernameLoginPage();
        enterUsernameLoginPage(username);
        clickPasswordLoginPage();
        enterPasswordLoginPage(password);
        clickLoginButton();
        WaitUtils.waitForPageToLoad(driver);
    }
}
