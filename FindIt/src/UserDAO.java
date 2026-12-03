import java.sql.*;

public class UserDAO {

    // Returns the user's role if the login is correct.
    // Throws InvalidLoginException for a wrong username/password,
    // and SQLException if the database itself can't be reached.
    public String authenticate(String username, String password)
            throws InvalidLoginException, SQLException {

        String sql = "SELECT role FROM users WHERE username = ? AND password_hash = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role");
                }
                throw new InvalidLoginException("Invalid username or password.");
            }
        }
    }
}
