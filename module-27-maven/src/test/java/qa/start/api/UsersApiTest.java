package qa.start.api;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import qa.start.support.DemoServer;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Стартовый проект")
@Feature("API")
class UsersApiTest {

    /** Пользователь из ответа API. */
    record User(int id, String name, String role) {
    }

    private static DemoServer server;

    @BeforeAll
    static void startServer() throws Exception {
        server = DemoServer.start();
        RestAssured.baseURI = server.baseUrl();
        // Запросы и ответы попадут в Allure-отчёт
        RestAssured.filters(new AllureRestAssured());
    }

    @AfterAll
    static void stopServer() {
        RestAssured.reset();
        server.close();
    }

    @Test
    @DisplayName("GET /api/users/1 возвращает пользователя")
    void returnsExistingUser() {
        given()
                .when()
                .get("/api/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Анна"));
    }

    @Test
    @DisplayName("Ответ превращается в Java-объект User")
    void mapsResponseToObject() {
        User user = given()
                .when()
                .get("/api/users/1")
                .then()
                .statusCode(200)
                .extract()
                .as(User.class);

        assertEquals(new User(1, "Анна", "tester"), user);
    }

    @Test
    @DisplayName("GET /api/users/999 отвечает 404")
    void returnsNotFoundForUnknownUser() {
        given()
                .when()
                .get("/api/users/999")
                .then()
                .statusCode(404)
                .body("error", equalTo("user not found"));
    }
}
