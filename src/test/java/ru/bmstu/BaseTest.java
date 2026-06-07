package ru.bmstu;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.NoSuchElementException;
import io.qameta.allure.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected FluentWait<WebDriver> fluentWait;

    protected static String BASE_URL;
    protected static int IMPLICIT_TIMEOUT;
    protected static int EXPLICIT_TIMEOUT;
    protected static int PAGE_LOAD_TIMEOUT;

    static {
        loadConfig();
    }

    private static void loadConfig() {
        try (InputStream input = BaseTest.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            Properties props = new Properties();
            props.load(input);
            BASE_URL = props.getProperty("base.url", "http://www.uitestingplayground.com");
            IMPLICIT_TIMEOUT = Integer.parseInt(props.getProperty("timeout.implicit", "5"));
            EXPLICIT_TIMEOUT = Integer.parseInt(props.getProperty("timeout.explicit", "15"));
            PAGE_LOAD_TIMEOUT = Integer.parseInt(props.getProperty("timeout.page.load", "30"));
            log.info("Конфигурация загружена: BASE_URL={}", BASE_URL);
        } catch (Exception e) {
            log.warn("Не удалось загрузить config.properties, используются значения по умолчанию");
            BASE_URL = "http://www.uitestingplayground.com";
            IMPLICIT_TIMEOUT = 5;
            EXPLICIT_TIMEOUT = 15;
            PAGE_LOAD_TIMEOUT = 30;
        }
    }

    @BeforeEach
    public void setUp() {
        log.info("Конфигурация WebDriver");

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_TIMEOUT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT));

        fluentWait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class);

        log.info("WebDriver настроен успешно");
    }

    @AfterEach
    public void tearDown() {
        log.info("Закрытие WebDriver");
        if (driver != null) {
            driver.quit();
        }
    }

    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] takeScreenshot() {
        log.error("Снимок экрана с при ошибке");
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    protected void navigateTo(String path) {
        String url = BASE_URL + path;
        log.info("Переход на URL: {}", url);
        driver.get(url);
    }

    protected static String getBaseUrl() {
        return BASE_URL;
    }
}