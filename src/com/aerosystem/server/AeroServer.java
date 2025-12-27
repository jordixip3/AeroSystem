package com.aerosystem.server;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import com.aerosystem.services.*;
import com.aerosystem.model.*;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.List;
import java.util.Scanner;
import java.nio.charset.StandardCharsets;

public class AeroServer {

    private static InventoryService inventoryService;
    private static CRMService crmService;
    private static BookingService bookingService;

    public static void main(String[] args) throws IOException {
        // Init Services
        inventoryService = new InventoryService();
        crmService = new CRMService();
        bookingService = new BookingService(inventoryService, crmService);

        // Init Server
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        // Define Routes
        server.createContext("/api/inventory", new InventoryHandler());
        server.createContext("/api/crm", new CRMHandler());
        server.createContext("/api/book", new BookingHandler());

        server.setExecutor(null); // Default executor
        System.out.println("Aviation Service System API started on port " + port);
        System.out.println("Endpoints:");
        System.out.println("  GET  /api/inventory?from=MAD&to=JFK");
        System.out.println("  GET  /api/crm?id=1");
        System.out.println("  POST /api/book (Body: flightId,passengerId)");
        server.start();
    }

    // --- Handlers ---

    // 1. Inventory Handler (GET /api/inventory?from=A&to=B)
    static class InventoryHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            if ("GET".equals(t.getRequestMethod())) {
                String query = t.getRequestURI().getQuery();
                String from = getQueryParam(query, "from");
                String to = getQueryParam(query, "to");

                List<Flight> results = inventoryService.search(from, to);

                // Manual JSON builder
                StringBuilder json = new StringBuilder("[");
                for (int i = 0; i < results.size(); i++) {
                    Flight f = results.get(i);
                    json.append(String.format("{\"id\":\"%s\",\"origin\":\"%s\",\"dest\":\"%s\",\"price\":%.2f}",
                            f.getId(), f.getOrigin(), f.getDestination(), f.getPrice()));
                    if (i < results.size() - 1)
                        json.append(",");
                }
                json.append("]");

                sendResponse(t, 200, json.toString());
            } else {
                sendResponse(t, 405, "Method Not Allowed");
            }
        }
    }

    // 2. CRM Handler (GET /api/crm?id=1)
    static class CRMHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            if ("GET".equals(t.getRequestMethod())) {
                String query = t.getRequestURI().getQuery();
                String id = getQueryParam(query, "id");

                Passenger p = crmService.getCustomer(id);
                if (p != null) {
                    String json = String.format("{\"id\":\"%s\",\"name\":\"%s\",\"tier\":\"%s\",\"miles\":%d}",
                            p.getId(), p.getName(), p.getTier(), p.getMiles());
                    sendResponse(t, 200, json);
                } else {
                    sendResponse(t, 404, "{\"error\":\"Passenger not found\"}");
                }
            }
        }
    }

    // 3. Booking Handler (POST /api/book)
    // Body: "flightId=IB6251&passengerId=1" (x-www-form-urlencoded style for
    // simplicity)
    // Or simplified raw text parsing from body.
    static class BookingHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            if ("POST".equals(t.getRequestMethod())) {
                Scanner scanner = new Scanner(t.getRequestBody(), StandardCharsets.UTF_8.name());
                String body = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";

                // Naive parsing of body "flightId=X,passengerId=Y"
                // Let's assume user sends "flightId=...&passengerId=..." standard form data
                String flightId = getQueryParam(body, "flightId");
                String passengerId = getQueryParam(body, "passengerId");

                try {
                    Reservation res = bookingService.createBooking(flightId, passengerId);
                    String json = String.format("{\"status\":\"CONFIRMED\",\"pnr\":\"%s\",\"flight\":\"%s\"}",
                            res.getPnr(), res.getFlightId());
                    sendResponse(t, 200, json);
                } catch (Exception e) {
                    sendResponse(t, 400, "{\"error\":\"" + e.getMessage() + "\"}");
                }
            }
        }
    }

    // --- Utils ---
    private static void sendResponse(HttpExchange t, int statusCode, String response) throws IOException {
        t.getResponseHeaders().set("Content-Type", "application/json");
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        t.sendResponseHeaders(statusCode, bytes.length);
        OutputStream os = t.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private static String getQueryParam(String query, String key) {
        if (query == null)
            return null;
        for (String param : query.split("&")) {
            String[] pair = param.split("=");
            if (pair.length > 1 && pair[0].equals(key)) {
                return pair[1];
            }
        }
        return null;
    }
}
