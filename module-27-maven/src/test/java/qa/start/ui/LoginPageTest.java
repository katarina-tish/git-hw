package qa.start.ui;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import qa.start.support.DemoServer;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * UI-тест в Google Chrome. Драйвер для браузера Selenium скачивает сам при первом запуске.
 * Без окна браузера: ./mvnw test -Dheadless=true
 */
@Epic("Стартовый проект")
@Feature("UI")
class LoginPageTest {

    private static DemoServer server;
    private WebDriver driver;

    @BeforeAll
    static void startServer() throws Exception {
        server = DemoServer.start();
    }

    @AfterAll
    static void stopServer() {
        server.close();
    }

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Страница входа приветствует пользователя по имени")
    void greetsUserByName() {
        Allure.step("Открыть страницу входа", () -> driver.get(server.baseUrl() + "/"));
        Allure.step("Ввести имя и нажать «Войти»", () -> {
            driver.findElement(By.id("name")).sendKeys("Анна");
            driver.findElement(By.id("login")).click();
        });
        Allure.step("Проверить приветствие", () ->
                assertEquals("Привет, Анна!", driver.findElement(By.id("greeting")).getText()));
    }
}
