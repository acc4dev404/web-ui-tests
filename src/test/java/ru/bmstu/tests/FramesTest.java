package ru.bmstu.tests;

import ru.bmstu.BaseTest;
import ru.bmstu.pages.FramesPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("UI Тестирование")
@Feature("Фреймы")
public class FramesTest extends BaseTest {

    @Test
    @Story("Нажатие кнопок во фреймах")
    @Description("Проверка нажатия кнопок во внешнем и внутреннем фрейме с использованием разных стратегий поиска")
    @Severity(SeverityLevel.NORMAL)
    public void testButtonsInFrames() {

        Allure.step("Открыть страницу /frames", () -> {
            navigateTo("/frames");
            Allure.addAttachment("URL страницы", getBaseUrl() + "/frames");
            log.info("Открыта страница с фреймами");
        });

        // ========== Внешний фрейм ==========
        Allure.step("Переключиться на внешний фрейм", () -> {
            FramesPage page = new FramesPage(driver);
            page.switchToOuterFrame();
            takeScreenshot();
        });

        Allure.step("Нажать кнопку через data-* attribute (data-action='edit')", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByDataAttribute();
            String result = page.getResultText();
            log.info("Результат после нажатия: {}", result);
            Allure.addAttachment("Результат", result);
            assertTrue(result.contains("Edit"), "Должно быть 'Button pressed: Edit'");
        });

        Allure.step("Нажать кнопку через text ('Submit')", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByText();
            String result = page.getResultText();
            log.info("Результат после нажатия: {}", result);
            Allure.addAttachment("Результат", result);
            assertTrue(result.contains("Submit"), "Должно быть 'Button pressed: Submit'");
        });

        Allure.step("Нажать кнопку через name ('my-button')", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByName();
            String result = page.getResultText();
            log.info("Результат после нажатия: {}", result);
            Allure.addAttachment("Результат", result);
            assertTrue(result.contains("Click me"), "Должно быть 'Button pressed: Click me'");
        });

        Allure.step("Нажать кнопку через class с помощью XPath ('btn-class')", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByClassXPath();
            String result = page.getResultText();
            log.info("Результат после нажатия: {}", result);
            Allure.addAttachment("Результат", result);
            assertTrue(result.contains("Primary"), "Должно быть 'Button pressed: Primary'");
        });

        // ========== Внутренний фрейм ==========
        Allure.step("Переключиться на внутренний фрейм", () -> {
            FramesPage page = new FramesPage(driver);
            page.switchToInnerFrame();
            takeScreenshot();
            log.info("Переключились на внутренний фрейм");
        });

        Allure.step("Во внутреннем фрейме: нажать кнопку через data-* attribute", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByDataAttribute();
            String result = page.getResultText();
            log.info("Результат во внутреннем фрейме: {}", result);
            Allure.addAttachment("Результат (внутренний фрейм)", result);
            assertTrue(result.contains("Edit"), "Должно быть 'Button pressed: Edit'");
        });

        Allure.step("Во внутреннем фрейме: нажать кнопку через text", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByText();
            String result = page.getResultText();
            log.info("Результат во внутреннем фрейме: {}", result);
            Allure.addAttachment("Результат (внутренний фрейм)", result);
            assertTrue(result.contains("Submit"), "Должно быть 'Button pressed: Submit'");
        });

        Allure.step("Во внутреннем фрейме: нажать кнопку через name", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByName();
            String result = page.getResultText();
            log.info("Результат во внутреннем фрейме: {}", result);
            Allure.addAttachment("Результат (внутренний фрейм)", result);
            assertTrue(result.contains("Click me"), "Должно быть 'Button pressed: Click me'");
        });

        Allure.step("Во внутреннем фрейме: нажать кнопку через class с помощью XPath", () -> {
            FramesPage page = new FramesPage(driver);
            page.clickButtonByClassXPath();
            String result = page.getResultText();
            log.info("Результат во внутреннем фрейме: {}", result);
            Allure.addAttachment("Результат (внутренний фрейм)", result);
            assertTrue(result.contains("Primary"), "Должно быть 'Button pressed: Primary'");
        });

        Allure.step("Вернуться к основному контенту", () -> {
            FramesPage page = new FramesPage(driver);
            page.switchToDefaultContent();
            log.info("Тест PASS - все кнопки во фреймах нажаты успешно");
            Allure.addAttachment("Результат теста", "УСПЕХ - Все кнопки нажаты");
        });
    }
}