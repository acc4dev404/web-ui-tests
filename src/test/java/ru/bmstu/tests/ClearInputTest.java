package ru.bmstu.tests;

import ru.bmstu.BaseTest;
import ru.bmstu.pages.ClearInputPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("UI Тестирование")
@Feature("Очистка полей ввода")
public class ClearInputTest extends BaseTest {

    @Test
    @Story("Очистка 9 полей")
    @Description("Проверка очистки всех полей ввода на странице /clearinput")
    @Severity(SeverityLevel.NORMAL)
    public void testClearAllFields() {

        Allure.step("Открыть страницу /clearinput", () -> {
            navigateTo("/clearinput");
            Allure.addAttachment("URL страницы", getBaseUrl() + "/clearinput");
            log.info("Открыта страница с полями ввода");
        });

        Allure.step("Проверить начальный статус", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            String status = page.getStatusText();
            log.info("Начальный статус: {}", status);
            Allure.addAttachment("Начальный статус", status);
            assertTrue(status.contains("Non-empty fields remaining: 9"));
        });

        Allure.step("Очистить поле Input (type=text)", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearTextInput();
            log.info("Поле Input очищено");
        });

        Allure.step("Очистить поле Textarea", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearTextarea();
            log.info("Поле Textarea очищено");
        });

        Allure.step("Очистить поле Password", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearPasswordInput();
            log.info("Поле Password очищено");
        });

        Allure.step("Очистить поле Email", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearEmailInput();
            log.info("Поле Email очищено");
        });

        Allure.step("Очистить поле Number", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearNumberInput();
            log.info("Поле Number очищено");
        });

        Allure.step("Очистить поле Search", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearSearchInput();
            log.info("Поле Search очищено");
        });

        Allure.step("Очистить поле Url", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearUrlInput();
            log.info("Поле Url очищено");
        });

        Allure.step("Очистить поле Tel", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearTelInput();
            log.info("Поле Tel очищено");
        });

        Allure.step("Очистить поле Editable Div", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            page.clearEditableDiv();
            log.info("Поле Editable Div очищено");
        });

        Allure.step("Проверить финальный статус", () -> {
            ClearInputPage page = new ClearInputPage(driver);
            String status = page.getStatusText();
            log.info("Финальный статус: {}", status);
            Allure.addAttachment("Финальный статус", status);

            try {
                assertTrue(status.equals("All fields are cleared!"), "Все поля должны быть очищены");
                log.info("Тест PASS - все поля очищены");
                Allure.addAttachment("Результат теста", "УСПЕХ - Все поля очищены");
            } catch (AssertionError e) {
                log.error("Тест FAILED: {}", e.getMessage());
                takeScreenshot();
                Allure.addAttachment("Результат теста", "FAILED - Не все поля очищены");
                throw e;
            }
        });
    }
}