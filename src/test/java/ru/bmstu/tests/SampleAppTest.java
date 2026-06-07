package ru.bmstu.tests;

import ru.bmstu.BaseTest;
import ru.bmstu.pages.SampleAppPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("UI Тестирование")
@Feature("Sample App")
public class SampleAppTest extends BaseTest {

    @Test
    @Story("Авторизация пользователя")
    @Description("Проверка успешного входа в систему с валидными учетными данными")
    @Severity(SeverityLevel.CRITICAL)
    public void testSuccessfulLogin() {

        Allure.step("Открыть страницу /sampleapp", () -> {
            navigateTo("/sampleapp");
            Allure.addAttachment("URL страницы", getBaseUrl() + "/sampleapp");
            log.info("Открыта страница авторизации");
        });

        Allure.step("Проверить начальный статус", () -> {
            SampleAppPage page = new SampleAppPage(driver);
            String status = page.getLoginStatus();
            log.info("Начальный статус: {}", status);
            Allure.addAttachment("Начальный статус", status);
            assertTrue(status.contains("User logged out"), "Пользователь должен быть не авторизован");
        });

        Allure.step("Ввести имя пользователя 'testuser'", () -> {
            SampleAppPage page = new SampleAppPage(driver);
            page.enterUserName("testuser");
            log.info("Имя пользователя 'testuser' введено");
            Allure.addAttachment("Имя пользователя", "testuser");
        });

        Allure.step("Ввести пароль 'pwd'", () -> {
            SampleAppPage page = new SampleAppPage(driver);
            page.enterPassword("pwd");
            log.info("Пароль 'pwd' введен");
            Allure.addAttachment("Пароль", "pwd");
        });

        Allure.step("Нажать кнопку Log In", () -> {
            SampleAppPage page = new SampleAppPage(driver);
            page.clickLoginButton();
            log.info("Кнопка Log In нажата");
            Allure.addAttachment("Действие", "Выполнен клик по кнопке Log In");
        });

        Allure.step("Проверить статус после входа", () -> {
            SampleAppPage page = new SampleAppPage(driver);
            String status = page.getLoginStatus();
            log.info("Статус после входа: {}", status);
            Allure.addAttachment("Статус после входа", status);

            try {
                assertTrue(page.isLoginSuccessful(), "Должно быть сообщение 'Welcome, [username]!'");
                log.info("Тест PASS - вход выполнен успешно");
                Allure.addAttachment("Результат теста", "УСПЕХ - Пользователь авторизован");
            } catch (AssertionError e) {
                log.error("Тест FAILED: {}", e.getMessage());
                takeScreenshot();
                Allure.addAttachment("Результат теста", "FAILED - Ошибка авторизации");
                throw e;
            }
        });

        Allure.step("Проверить что кнопка изменилась на Log Out", () -> {
            SampleAppPage page = new SampleAppPage(driver);
            String buttonText = page.getLoginButtonText();
            log.info("Текст кнопки: {}", buttonText);
            Allure.addAttachment("Текст кнопки", buttonText);
            assertTrue(buttonText.equals("Log Out"), "Кнопка должна измениться на 'Log Out'");
        });
    }
}