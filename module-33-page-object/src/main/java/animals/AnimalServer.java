package animals;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class AnimalServer implements AutoCloseable {
    private final HttpServer server;
    private final String template;
    private final AnimalBox<Cat> catBox = new AnimalBox<>(new Cat("Мурка"));
    private final AnimalBox<Dog> dogBox = new AnimalBox<>(new Dog("Бобик"));

    private AnimalServer(HttpServer server, String template) {
        this.server = server;
        this.template = template;
    }

    public static AnimalServer start() throws IOException {
        String template;
        try (InputStream input = AnimalServer.class.getResourceAsStream("/animals.html")) {
            if (input == null) {
                throw new IOException("Страница не найдена");
            }
            template = new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }

        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AnimalServer app = new AnimalServer(server, template);
        server.createContext("/", app::handlePage);
        server.start();
        return app;
    }

    public String baseUrl() {
        return "http://127.0.0.1:" + server.getAddress().getPort();
    }

    private void handlePage(HttpExchange exchange) throws IOException {
        Map<String, String> params = new HashMap<>();
        String query = exchange.getRequestURI().getQuery();

        if (query != null) {
            for (String part : query.split("&")) {
                String[] pair = part.split("=", 2);
                if (pair.length == 2) {
                    params.put(pair[0], pair[1]);
                }
            }
        }

        Animal animal = catBox.getAnimal();
        if ("DOG".equals(params.get("animal"))) {
            animal = dogBox.getAnimal();
        }

        String result = "Выберите действие";
        String action = params.getOrDefault("action", "");

        switch (action) {
            case "eat":
                result = animal.eat();
                break;
            case "sound":
                result = animal.makeSound();
                break;
            case "play":
                result = ((Pet) animal).play();
                break;
            default:
                break;
        }

        String html = template
                .replace("{{catSelected}}", animal.getType() == AnimalType.CAT ? "selected" : "")
                .replace("{{dogSelected}}", animal.getType() == AnimalType.DOG ? "selected" : "")
                .replace("{{result}}", result);

        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
        exchange.sendResponseHeaders(200, bytes.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }

    @Override
    public void close() {
        server.stop(0);
    }

    public static void main(String[] args) throws IOException {
        AnimalServer app = start();
        System.out.println("Страница животных: " + app.baseUrl());
    }
}
