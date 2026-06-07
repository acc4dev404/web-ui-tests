package ru.bmstu.tests;

import ru.bmstu.BaseTest;
import ru.bmstu.pages.ClickPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@Epic("UI Тестирование")
@Feature("Кнопка Click")
public class ClickTest extends BaseTest {

    @Test
    @Story("Изменение цвета кнопки")
    @Description("Проверка изменения цвета кнопки после клика")
    @Severity(SeverityLevel.NORMAL)
    public void testButtonColorChangesAfterClick() {

        Allure.step("Открыть страницу /click", () -> {
            navigateTo("/click");
            Allure.addAttachment("URL страницы", getBaseUrl() + "/click");
            log.info("Открыта страница с кнопкой");
        });

        Allure.step("Получить цвет кнопки до клика", () -> {
            ClickPage page = new ClickPage(driver);
            String colorBefore = page.getColor();
            log.info("Цвет кнопки до клика: {}", colorBefore);
            Allure.addAttachment("Цвет до клика", colorBefore);
        });

        Allure.step("Нажать на кнопку", () -> {
            ClickPage page = new ClickPage(driver);
            page.click();
            log.info("Кнопка нажата");
            Allure.addAttachment("Действие", "Выполнен клик по кнопке #badButton");
        });

        Allure.step("Получить цвет кнопки после клика", () -> {
            ClickPage page = new ClickPage(driver);
            String colorAfter = page.getColor();
            log.info("Цвет кнопки после клика: {}", colorAfter);
            Allure.addAttachment("Цвет после клика", colorAfter);
        });

        Allure.step("Сравнить цвета", () -> {
            ClickPage page = new ClickPage(driver);
            String colorBefore = page.getColor();
            String colorAfter = page.getColor();

            log.info("Проверка: цвет до={}, цвет после={}", colorBefore, colorAfter);

            try {
                assertNotEquals(colorBefore, colorAfter,"Цвет кнопки должен измениться после клика. Было: " + colorBefore + ", Стало: " + colorAfter);
                log.info("Тест PASS - цвета разные");
                Allure.addAttachment("Результат теста", "УСПЕХ - Цвета отличаются");
            } catch (AssertionError e) {
                log.error("Тест FAILED: {}", e.getMessage());
                takeScreenshot();
                Allure.addAttachment("Результат теста", "FAILED - Цвета одинаковые");
                throw e;
            }
        });
    }
}