
package com.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;

public class App {

    // Vulnerability: Hardcoded credentials
    private static final String DB_USERNAME = "admin";
    private static final String DB_PASSWORD = "admin123";

    public static void main(String[] args) {

        System.out.println("Starting application...");

        App app = new App();

        app.login("admin", "admin123");
        app.calculateAverage(100, 0);
        app.checkUser("admin");
        app.processUser("Guru");
        app.processCustomer("Guru");

        System.out.println("Application completed.");
    }

    // Bug: String comparison using ==
    public void checkUser(String username) {

        if (username == "admin") {
            System.out.println("Admin user detected");
        } else {
            System.out.println("Normal user");
        }
    }

    // Code smell: Unused variable
    // Bug: Possible division by zero
    public int calculateAverage(int total, int count) {

        int unusedValue = 100;

        return total / count;
    }

    // Vulnerability: Hardcoded credentials
    public boolean login(String username, String password) {

        if (username.equals(DB_USERNAME)
                && password.equals(DB_PASSWORD)) {

            System.out.println("Login successful");
            return true;
        }

        return false;
    }

    // Vulnerability: SQL injection risk
    public void getUser(Connection connection, String username)
            throws Exception {

        Statement statement = connection.createStatement();

        String query = "SELECT * FROM users WHERE username = '"
                + username + "'";

        statement.executeQuery(query);
    }

    // Vulnerability: Command injection risk
    public void executeCommand(String userInput) throws IOException {

        String command = "ping " + userInput;

        Runtime.getRuntime().exec(command);
    }

    // Code smell: Resource leak
    public void readFile(String filePath) throws IOException {

        FileInputStream input = new FileInputStream(filePath);

        input.read();
    }

    // Duplicated code block - Method 1
    public void processUser(String name) {

        System.out.println("Processing user: " + name);
        System.out.println("Validating user: " + name);
        System.out.println("Saving user: " + name);
        System.out.println("User processed successfully");
    }

    // Duplicated code block - Method 2
    public void processCustomer(String name) {

        System.out.println("Processing user: " + name);
        System.out.println("Validating user: " + name);
        System.out.println("Saving user: " + name);
        System.out.println("User processed successfully");
    }

    // Code smell: Complex method
    public void checkOrder(int amount, boolean active,
                           boolean verified, boolean premium) {

        if (amount > 1000) {
            if (active) {
                if (verified) {
                    if (premium) {
                        System.out.println("Premium order approved");
                    } else {
                        System.out.println("Regular order approved");
                    }
                } else {
                    System.out.println("Verification required");
                }
            } else {
                System.out.println("Account inactive");
            }
        } else {
            System.out.println("Order amount too low");
        }
    }
}
