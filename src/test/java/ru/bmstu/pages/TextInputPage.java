package ru.bmstu.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextInputPage extends BasePage {

    @FindBy(id = "newButtonName")
    private WebElement textInput;

    @FindBy(id = "updatingButton")
    private WebElement button;

    public TextInputPage(WebDriver driver) {
        super(driver);
    }

    public void enterText(String text) {
        type(textInput, text);
    }

    public void clickUpdateButton() {
        click(button);
    }

    public String getButtonText() {
        return getText(button);
    }
}