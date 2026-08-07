import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginService {

    private static final String URL =
            "jdbc:mysql://localhost:3306/app";

    private static final String USER =
            System.getenv("DB_USER");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    public boolean authenticate(String username, String password) {

        if (username == null || password == null ||
                username.isBlank() || password.isBlank()) {
            return false;
        }

        String sql =
                "SELECT id FROM users WHERE username=? AND password=?";

        try (
                Connection connection =
                        DriverManager.getConnection(URL, USER, PASSWORD);

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {

                return resultSet.next();

            }

        } catch (Exception ex) {

            System.err.println(
                    "Database authentication failed: " + ex.getMessage());

            return false;
        }
    }

    public static void main(String[] args) {

        LoginService service = new LoginService();

        boolean success =
                service.authenticate("admin", "1234");

        System.out.println(success
                ? "Login Successful"
                : "Invalid Credentials");
    }
}
