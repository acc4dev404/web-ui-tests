# UI автотесты для uitestingplayground.com

Автотесты для сайта [UI Test Automation Playground](http://www.uitestingplayground.com)

## Технологии

- Java 21
- Maven
- Selenium WebDriver
- JUnit 5
- Allure Report
- WebDriverManager
- SLF4J

## Покрытые сценарии

| Страница | URL | Тест-кейс |
|----------|-----|-----------|
| Sample App | `/sampleapp` | Успешный логин с валидными данными |
| Frames | `/frames` | Нажатие кнопок во внешнем и внутреннем фрейме (4 стратегии поиска) |
| Click | `/click` | Проверка изменения цвета кнопки после клика |
| Text Input | `/textinput` | Изменение названия кнопки после ввода текста |
| Clear Input | `/clearinput` | Очистка 9 полей ввода (input, textarea, contenteditable div) |

## Структура проекта

```
src/
├── test/
│   ├── java/ru/bmstu/
│   │   ├── BaseTest.java              # Базовый класс с настройкой WebDriver
│   │   ├── pages/                     # Page Object Model
│   │   │   ├── BasePage.java
│   │   │   ├── ClickPage.java
│   │   │   ├── ClearInputPage.java
│   │   │   ├── FramesPage.java
│   │   │   ├── SampleAppPage.java
│   │   │   └── TextInputPage.java
│   │   ├── tests/                     # Тесты
│   │   │   ├── ClickTest.java
│   │   │   ├── ClearInputTest.java
│   │   │   ├── FramesTest.java
│   │   │   ├── SampleAppTest.java
│   │   │   └── TextInputTest.java
│   │   └── utils/
│   │       └── WaitHelper.java
│   └── resources/
│       ├── allure.properties
│       └── config.properties
```

## Запуск тестов

### Предварительные требования

- Java 21
- Maven 3.8+
- Google Chrome (последняя версия)

### Команды

```bash
# Клонировать репозиторий
git clone https://github.com/acc4dev404/web-ui-tests.git
cd web-ui-tests

# Запустить все тесты
mvn clean test

# Запустить конкретный тест
mvn test -Dtest=ClickTest
mvn test -Dtest=ClearInputTest
mvn test -Dtest=FramesTest
mvn test -Dtest=SampleAppTest
mvn test -Dtest=TextInputTest

# Сгенерировать и открыть Allure отчет
mvn allure:serve

# Только сгенерировать отчет
mvn allure:report
# Отчет будет в target/site/allure-maven/index.html
```

## Конфигурация

Файл `src/test/resources/config.properties`:

```properties
base.url=http://www.uitestingplayground.com
timeout.implicit=5
timeout.explicit=15
timeout.page.load=30
browser=chrome
```

## Allure отчет

После запуска `mvn allure:serve` откроется браузер с отчетом, где будет:

- Общее количество тестов: 5
- Статус прохождения: 100% (при успешном прогоне)
- Детальные шаги каждого теста
- Вложения (URL, статусы, цвета, скриншоты при ошибках)

## Результаты

![Пример отчета](assets/1.png "Пример отчета")
![Пример отчета](assets/2.png "Пример отчета")
![Пример отчета](assets/3.png "Пример отчета")


## Особенности реализации

- **PageFactory** - для работы с элементами страниц
- **WaitHelper** - явные ожидания с таймаутами
- **Allure** - детальное логирование и отчетность
- **SLF4J** - логирование в консоль
- **config.properties** - вынесены настройки URL и таймаутов

## 5. allure.properties

```properties
allure.results.directory=target/allure-results
```

## 6. Структура ресурсов

```
src/test/resources/
├── allure.properties
└── config.properties
```

## Запуск для формирования отчета:

```bash
mvn clean test
mvn allure:serve
```