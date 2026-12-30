package shop;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.util.Set;

public class ShopServer implements AutoCloseable {
    private static final Set<String> FILES = Set.of(
            "login.html", "catalog.html", "cart.html", "shop.js", "shop.css");
    private final HttpServer server;

    private ShopServer(HttpServer server) {
        this.server = server;
    }

    public static ShopServer start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        ShopServer shop = new ShopServer(server);
        server.createContext("/", shop::handle);
        server.start();
        return shop;
    }

    public String baseUrl() {
        return "http://127.0.0.1:" + server.getAddress().getPort();
    }

    private void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        String file = path.equals("/") ? "login.html" : path.substring(1);
        try {
            if (!FILES.contains(file)) {
                exchange.sendResponseHeaders(404, -1);
                return;
            }
            try (InputStream input = ShopServer.class.getResourceAsStream("/" + file)) {
                if (input == null) {
                    exchange.sendResponseHeaders(404, -1);
                    return;
                }
                byte[] data = input.readAllBytes();
                String type = file.endsWith(".js") ? "application/javascript" :
                        file.endsWith(".css") ? "text/css" : "text/html";
                exchange.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
                exchange.sendResponseHeaders(200, data.length);
                exchange.getResponseBody().write(data);
            }
        } finally {
            exchange.close();
        }
    }

    @Override
    public void close() {
        server.stop(0);
    }

    public static void main(String[] args) throws IOException {
        ShopServer shop = start();
        System.out.println("Mini-shop: " + shop.baseUrl());
    }
}
