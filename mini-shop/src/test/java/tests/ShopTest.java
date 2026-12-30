package tests;

import shop.ShopServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.LoginPage;
import pages.CatalogPage;
import pages.CartPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShopTest {
    private static ShopServer server;
    private WebDriver driver;
    private LoginPage loginPage;
    private CatalogPage catalogPage;
    private CartPage cartPage;

    @BeforeAll
    static void startServer() throws Exception {
        server = ShopServer.start();
    }

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        loginPage = new LoginPage(driver);
        catalogPage = new CatalogPage(driver);
        cartPage = new CartPage(driver);
        loginPage.open(server.baseUrl());
    }

    @Test
    void successfulLogin() {
        loginPage.login("student", "demo123");
        assertEquals("Каталог", catalogPage.getTitle());
    }

    @Test
    void invalidLogin() {
        loginPage.login("student", "wrong");
        assertEquals("Неверный логин или пароль", loginPage.getError());
    }

    @Test
    void catalogContainsProducts() {
        loginPage.login("student", "demo123");
        assertEquals(2, catalogPage.getProductCount());
    }

    @Test
    void addProductToCart() {
        loginPage.login("student", "demo123");
        catalogPage.addMug();
        assertEquals("1", catalogPage.getCartCount());
        catalogPage.openCart();
        assertEquals("Кружка", cartPage.getItemName());
        assertEquals("990 ₽", cartPage.getTotal());
    }

    @Test
    void removeProductFromCart() {
        loginPage.login("student", "demo123");
        catalogPage.addMug();
        catalogPage.openCart();
        cartPage.removeMug();
        assertEquals("Корзина пуста", cartPage.getEmptyMessage());
        assertEquals("0 ₽", cartPage.getTotal());
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterAll
    static void stopServer() {
        if (server != null) {
            server.close();
        }
    }
}
