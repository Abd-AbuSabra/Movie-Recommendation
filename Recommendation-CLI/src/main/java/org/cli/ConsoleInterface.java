package org.cli;

import java.util.Scanner;

public class ConsoleInterface {

    private final Scanner scanner = new Scanner(System.in);
    private final HttpService httpService = new HttpService();

    public void start() {
        System.out.println("=== Recommendation CLI ===");

        while (true) {
            System.out.println("\nEnter command (or 'exit' to quit):");
            String commandLine = scanner.nextLine().trim();
            if (commandLine.equalsIgnoreCase("exit")) break;

            if (commandLine.startsWith("POST")) {
                handlePost(commandLine);
            } else if (commandLine.startsWith("GET")) {
                handleGet(commandLine);
            } else {
                System.out.println("Unknown command. Use POST or GET followed by endpoint.");
            }
        }

        System.out.println("Goodbye!");
    }

    private void handlePost(String commandLine) {
        try {
            String endpoint = commandLine.substring(5).trim();
            System.out.println("Enter JSON payload (end with empty line):");
            String jsonPayload = readJsonPayload();
            httpService.sendPost(endpoint, jsonPayload);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void handleGet(String commandLine) {
        try {
            String endpoint = commandLine.substring(4).trim();
            httpService.sendGet(endpoint);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private String readJsonPayload() {
        StringBuilder sb = new StringBuilder();
        String line;
        while (!(line = scanner.nextLine()).isBlank()) {
            sb.append(line);
        }
        return sb.toString();
    }
}
