package ru.bmstu.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ClearInputPage extends BasePage {

    @FindBy(id = "clearInput")
    private WebElement textInput;

    @FindBy(id = "clearTextarea")
    private WebElement textarea;

    @FindBy(id = "clearPassword")
    private WebElement passwordInput;

    @FindBy(id = "clearEmail")
    private WebElement emailInput;

    @FindBy(id = "clearNumber")
    private WebElement numberInput;

    @FindBy(id = "clearSearch")
    private WebElement searchInput;

    @FindBy(id = "clearUrl")
    private WebElement urlInput;

    @FindBy(id = "clearTel")
    private WebElement telInput;

    @FindBy(id = "clearContentEditable")
    private WebElement editableDiv;

    @FindBy(id = "opstatus")
    private WebElement statusLabel;

    public ClearInputPage(WebDriver driver) {
        super(driver);
    }

    public void clearTextInput() {
        textInput.clear();
    }

    public void clearTextarea() {
        textarea.clear();
    }

    public void clearPasswordInput() {
        passwordInput.clear();
    }

    public void clearEmailInput() {
        emailInput.clear();
    }

    public void clearNumberInput() {
        numberInput.clear();
    }

    public void clearSearchInput() {
        searchInput.clear();
    }

    public void clearUrlInput() {
        urlInput.clear();
    }

    public void clearTelInput() {
        telInput.clear();
    }

    public void clearEditableDiv() {
        editableDiv.sendKeys(Keys.CONTROL + "a");
        editableDiv.sendKeys(Keys.DELETE);
    }

    public String getStatusText() {
        waitHelper.waitForVisible(statusLabel);
        return statusLabel.getText();
    }
}