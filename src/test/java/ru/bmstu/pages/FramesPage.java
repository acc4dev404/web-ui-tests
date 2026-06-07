package ru.bmstu.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FramesPage extends BasePage {

    @FindBy(id = "frame-outer")
    private WebElement outerFrame;

    @FindBy(id = "frame-inner")
    private WebElement innerFrame;

    public FramesPage(WebDriver driver) {
        super(driver);
    }

    public void switchToOuterFrame() {
        driver.switchTo().frame(outerFrame);
    }

    public void switchToInnerFrame() {
        driver.switchTo().frame(innerFrame);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    public void clickButtonByDataAttribute() {
        WebElement button = driver.findElement(By.cssSelector("button[data-action='edit']"));
        button.click();
    }

    public void clickButtonByText() {
        WebElement button = driver.findElement(By.xpath("//button[text()='Submit']"));
        button.click();
    }

    public void clickButtonByName() {
        WebElement button = driver.findElement(By.cssSelector("button[name='my-button']"));
        button.click();
    }

    public void clickButtonByClassXPath() {
        WebElement button = driver.findElement(By.xpath("//button[contains(@class, 'btn-class')]"));
        button.click();
    }

    public String getResultText() {
        WebElement result = driver.findElement(By.id("result"));
        waitHelper.waitForVisible(result);
        return result.getText();
    }
}