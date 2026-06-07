package ru.bmstu.tests;

import ru.bmstu.BaseTest;
import ru.bmstu.pages.TextInputPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("UI Тестирование")
@Feature("Текстовое поле")
public class TextInputTest extends BaseTest {

    @Test
    @Story("Изменение названия кнопки")
    @Description("Проверка изменения названия кнопки после ввода текста и нажатия")
    @Severity(SeverityLevel.NORMAL)
    public void testButtonTextChanges() {

        Allure.step("Открыть страницу /textinput", () -> {
            navigateTo("/textinput");
            Allure.addAttachment("URL страницы", getBaseUrl() + "/textinput");
            log.info("Открыта страница с текстовым полем");
        });

        Allure.step("Ввести текст 'SuperButton' в поле ввода", () -> {
            TextInputPage page = new TextInputPage(driver);
            page.enterText("SuperButton");
            log.info("Текст 'SuperButton' введен");
            Allure.addAttachment("Введенный текст", "SuperButton");
        });

        Allure.step("Нажать на кнопку", () -> {
            TextInputPage page = new TextInputPage(driver);
            page.clickUpdateButton();
            log.info("Кнопка нажата");
            Allure.addAttachment("Действие", "Выполнен клик по кнопке #updatingButton");
        });

        Allure.step("Проверить название кнопки", () -> {
            TextInputPage page = new TextInputPage(driver);
            String buttonText = page.getButtonText();
            log.info("Название кнопки после нажатия: {}", buttonText);
            Allure.addAttachment("Название кнопки", buttonText);

            try {
                assertEquals("SuperButton", buttonText, "Название кнопки должно измениться на 'SuperButton'");
                log.info("Тест PASS - название кнопки изменилось на 'SuperButton'");
                Allure.addAttachment("Результат теста", "УСПЕХ - Название кнопки изменено");
            } catch (AssertionError e) {
                log.error("Тест FAILED: {}", e.getMessage());
                takeScreenshot();
                Allure.addAttachment("Результат теста", "FAILED - Название кнопки не изменилось");
                throw e;
            }
        });
    }
}