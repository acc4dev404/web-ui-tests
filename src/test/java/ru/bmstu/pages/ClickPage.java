package ru.bmstu.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.Color;

public class ClickPage extends BasePage {

    @FindBy(id = "badButton")
    private WebElement button;

    public ClickPage(WebDriver driver) {
        super(driver);
    }

    public void click() {
        click(button);
    }

    public String getColor() {
        waitHelper.waitForVisible(button);
        return Color.fromString(button.getCssValue("background-color")).asRgba();
    }
}