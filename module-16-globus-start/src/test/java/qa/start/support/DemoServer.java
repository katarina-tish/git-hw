package qa.start.support;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Небольшой веб-сервер для учебных тестов: запускается внутри теста на свободном порту,
 * поэтому тестам не нужен интернет и чужие сервисы.
 *
 * <ul>
 *     <li>{@code GET /} — HTML-страница входа (для UI-тестов);</li>
 *     <li>{@code GET /api/users/1} — JSON с пользователем (для API-тестов);</li>
 *     <li>любой другой пользователь — 404.</li>
 * </ul>
 */
public final class DemoServer implements AutoCloseable {

    private final HttpServer server;

    private DemoServer(HttpServer server) {
        this.server = server;
    }

    public static DemoServer start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/users/", DemoServer::handleUser);
        server.createContext("/", DemoServer::handlePage);
        server.start();
        return new DemoServer(server);
    }

    public String baseUrl() {
        return "http://127.0.0.1:" + server.getAddress().getPort();
    }

    @Override
    public void close() {
        server.stop(0);
    }

    private static void handleUser(HttpExchange exchange) throws IOException {
        String id = exchange.getRequestURI().getPath().substring("/api/users/".length());
        if ("1".equals(id)) {
            send(exchange, 200, "application/json; charset=utf-8",
                    "{\"id\": 1, \"name\": \"Анна\", \"role\": \"tester\"}");
        } else {
            send(exchange, 404, "application/json; charset=utf-8",
                    "{\"error\": \"user not found\"}");
        }
    }

    private static void handlePage(HttpExchange exchange) throws IOException {
        try (InputStream page = DemoServer.class.getResourceAsStream("/site/index.html")) {
            if (page == null) {
                send(exchange, 500, "text/plain; charset=utf-8", "index.html not found");
                return;
            }
            send(exchange, 200, "text/html; charset=utf-8",
                    new String(page.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    private static void send(HttpExchange exchange, int status, String contentType, String body)
            throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }
}
