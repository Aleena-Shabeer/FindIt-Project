import java.sql.*;

public class DBConnection {
    private static final String HOST = "192.168.64.1";   // change if needed (see WSL note below)
    private static final String DB   = "lost_and_found_db";
    private static final String USER = "findit";
    private static final String PASSWORD = "choose_a_password"; // your MySQL password

    // normal connection used by the app (database already exists)
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://" + HOST + ":3306/" + DB, USER, PASSWORD);
    }

    // server-only connection, used by DatabaseSetup before the database exists
    public static Connection getServerConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://" + HOST + ":3306/", USER, PASSWORD);
    }
}