import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SecureUserProfileFetcher {

    // FIX 1: Use Java's built-in logger instead of external libraries (No imports needed!)
    private static final Logger logger = Logger.getLogger(SecureUserProfileFetcher.class.getName());

    // FIX 2: Pass credentials securely as arguments so they aren't hardcoded in the source code
    public String getUserProfile(String dbUrl, String dbUser, String dbPass, String userId) {
        String result = "";

        // FIX 3: Basic Input Validation. Check if the ID is alphanumeric before hitting the database.
        if (userId == null || !userId.matches("^[0-9a-zA-Z\\-]+$")) {
            logger.warning("Security Warning: Invalid user ID format attempted.");
            return "Error: Invalid User ID";
        }

        // FIX 4: Parameterized query completely neutralizes SQL Injection attacks.
        String query = "SELECT username FROM users WHERE id = ?";

        // FIX 5: Try-with-resources automatically closes the database connections, preventing memory leaks.
        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPass);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            // Safely bind the user input to the query placeholder (?)
            pstmt.setString(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    result += "User: " + rs.getString("username") + " | ";
                }
            }
            
        } catch (SQLException e) {
            // FIX 6: Secure Error Handling.
            // We log the detailed error internally for developers, but return a safe, generic message to the user.
            logger.log(Level.SEVERE, "Database execution failed", e);
            return "Error: Could not retrieve user profile at this time.";
        }

        return result.isEmpty() ? "User not found" : result;
    }
}
