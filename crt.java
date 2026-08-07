package com.mergemind.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class SecureUserProfileFetcher {

    private static final Logger logger = LoggerFactory.getLogger(SecureUserProfileFetcher.class);
    
    // FIX 1: Use Dependency Injection for DataSource. 
    // Credentials remain safe in application.yml / environment variables.
    private final DataSource dataSource;

    public SecureUserProfileFetcher(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Optional<String> getUserProfile(String userId) {
        // FIX 2: Input Validation. Ensure ID is somewhat valid before hitting the DB.
        if (userId == null || !userId.matches("^[0-9a-fA-F\\-]+$")) {
            logger.warn("Invalid user ID format attempted: {}", userId);
            return Optional.empty();
        }

        // FIX 3: Parameterized query prevents SQL Injection.
        String query = "SELECT username FROM users WHERE id = ?";
        
        // FIX 4: Try-with-resources block automatically closes Connection, PreparedStatement, and ResultSet.
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setString(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of("User: " + rs.getString("username"));
                }
            }
        } catch (SQLException e) {
            // FIX 5: Secure error handling. 
            // Log the actual SQL error for developers, but return a safe empty optional to the caller.
            logger.error("Database error occurred while fetching user profile", e);
        }

        return Optional.empty();
    }
}
