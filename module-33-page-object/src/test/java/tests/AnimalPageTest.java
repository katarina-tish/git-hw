package tests;

import animals.AnimalServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.AnimalPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AnimalPageTest {
    private static AnimalServer server;
    private WebDriver driver;
    private AnimalPage page;

    @BeforeAll
    static void startServer() throws Exception {
        server = AnimalServer.start();
    }

    @BeforeEach
    void openPage() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        page = new AnimalPage(driver);
        page.open(server.baseUrl());
    }

    @ParameterizedTest
    @CsvSource({"CAT, Мурка ест", "DOG, Бобик ест"})
    void checkEat(String animal, String expected) {
        page.selectAnimal(animal);
        page.eat();
        assertEquals(expected, page.getResult());
    }

    @ParameterizedTest
    @CsvSource({"CAT, Мурка мяукает", "DOG, Бобик лает"})
    void checkSound(String animal, String expected) {
        page.selectAnimal(animal);
        page.makeSound();
        assertEquals(expected, page.getResult());
    }

    @ParameterizedTest
    @CsvSource({"CAT, Мурка играет с клубком", "DOG, Бобик играет с мячом"})
    void checkPlay(String animal, String expected) {
        page.selectAnimal(animal);
        page.play();
        assertEquals(expected, page.getResult());
    }

    @Test
    void changeAnimal() {
        page.selectAnimal("CAT");
        page.eat();
        assertEquals("Мурка ест", page.getResult());

        page.selectAnimal("DOG");
        page.makeSound();
        assertEquals("Бобик лает", page.getResult());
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
