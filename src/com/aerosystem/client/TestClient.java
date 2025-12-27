package com.aerosystem.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class TestClient {

    public static void main(String[] args) {
        try {
            System.out.println("--- 1. Testing Inventory API ---");
            sendGet("http://localhost:8080/api/inventory?from=MAD&to=JFK");

            System.out.println("\n--- 2. Testing CRM API ---");
            sendGet("http://localhost:8080/api/crm?id=1");

            System.out.println("\n--- 3. Testing Booking API ---");
            sendPost("http://localhost:8080/api/book", "flightId=IB6251&passengerId=1");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendGet(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        System.out.println("GET " + urlStr);
        System.out.println("Response Code: " + conn.getResponseCode());

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            System.out.println(inputLine);
        }
        in.close();
    }

    private static void sendPost(String urlStr, String urlParameters) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);

        OutputStream os = conn.getOutputStream();
        os.write(urlParameters.getBytes());
        os.flush();
        os.close();

        System.out.println("POST " + urlStr);
        System.out.println("Response Code: " + conn.getResponseCode());

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            System.out.println(inputLine);
        }
        in.close();
    }
}
