package com.mergemind.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserProfileFetcher {

    // FLAW 1: Hardcoded credentials (Severe Security Risk)
    String dbUrl = "jdbc:postgresql://localhost:5432/mergemind_db";
    String user = "admin";
    String pass = "SuperSecretPassword123!";

    public String getUserProfile(String userId) {
        String result = "";
        try {
            Connection conn = DriverManager.getConnection(dbUrl, user, pass);
            Statement stmt = conn.createStatement();

            // FLAW 2: SQL Injection! 
            // Untrusted user input is directly concatenated into the SQL query.
            String query = "SELECT username, email FROM users WHERE id = '" + userId + "'";

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                result += "User: " + rs.getString("username") + " | ";
            }

            // FLAW 3: Resource Leak. 
            // Neither the ResultSet, Statement, nor Connection are closed!

        } catch (Exception e) {
            // FLAW 4: Information Disclosure.
            // Printing stack trace and returning raw SQL errors directly to the caller.
            e.printStackTrace();
            return "Database Error: " + e.getMessage();
        }

        return result;
    }
}
