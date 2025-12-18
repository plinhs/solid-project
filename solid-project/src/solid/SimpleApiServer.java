package solid;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import solid.discount.PercentageDiscount;
import solid.order.*;
import solid.printer.StringInvoicePrinter;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class SimpleApiServer {

    public static void main(String[] args) throws Exception {
        int port = 8081;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        // Sadece API endpoint
        server.createContext("/api/invoice", SimpleApiServer::handleInvoice);

        server.start();
        System.out.println("REST API running on: http://localhost:" + port + "/api/invoice");
    }

    private static void handleInvoice(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equalsIgnoreCase("POST")) {
            ex.sendResponseHeaders(405, -1);
            return;
        }

        String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        double discountPercent = extractNumber(body, "discountPercent");

        Order order = new Order();
        String[] chunks = body.split("\\{");
        for (String c : chunks) {
            if (c.contains("\"name\"") && c.contains("\"price\"")) {
                String name = extractString(c, "name");
                double price = extractNumber(c, "price");
                order.addProduct(new Product(name, price));
            }
        }

        StringInvoicePrinter printer = new StringInvoicePrinter();
        OrderService service = new OrderService(new PercentageDiscount(discountPercent), printer);
        service.checkout(order);

        String json = "{ \"invoiceText\": " + jsonString(printer.getText()) + " }";
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);

        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static double extractNumber(String json, String key) {
        int i = json.indexOf("\"" + key + "\"");
        if (i < 0) return 0;
        int colon = json.indexOf(":", i);
        int end = json.indexOf(",", colon);
        if (end < 0) end = json.indexOf("}", colon);
        String num = json.substring(colon + 1, end).trim().replaceAll("[^0-9.\\-]", "");
        if (num.isBlank()) return 0;
        return Double.parseDouble(num);
    }

    private static String extractString(String frag, String key) {
        int i = frag.indexOf("\"" + key + "\"");
        if (i < 0) return "";
        int colon = frag.indexOf(":", i);
        int q1 = frag.indexOf("\"", colon + 1);
        int q2 = frag.indexOf("\"", q1 + 1);
        if (q1 < 0 || q2 < 0) return "";
        return frag.substring(q1 + 1, q2);
    }

    private static String jsonString(String s) {
        String escaped = s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "")
                .replace("\n", "\\n");
        return "\"" + escaped + "\"";
    }
}