package ru.bmstu.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SampleAppPage extends BasePage {

    @FindBy(css = "input[name='UserName']")
    private WebElement userNameInput;

    @FindBy(css = "input[name='Password']")
    private WebElement passwordInput;

    @FindBy(id = "login")
    private WebElement loginButton;

    @FindBy(id = "loginstatus")
    private WebElement loginStatus;

    public SampleAppPage(WebDriver driver) {
        super(driver);
    }

    public void enterUserName(String userName) {
        type(userNameInput, userName);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public String getLoginStatus() {
        return getText(loginStatus);
    }

    public void login(String userName, String password) {
        enterUserName(userName);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isLoginSuccessful() {
        String status = getLoginStatus();
        return status.contains("Welcome");
    }

    public String getLoginButtonText() {
        return getText(loginButton);
    }
}