import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup 
{
    public static void main(String[] args) 
    {
        try (Connection con = DBConnection.getServerConnection();
             Statement stmt = con.createStatement()) 
        {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS lost_and_found_db");
            stmt.executeUpdate("USE lost_and_found_db");

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS lost_items (
                    item_id INT AUTO_INCREMENT PRIMARY KEY,
                    item_name VARCHAR(100) NOT NULL,
                    category VARCHAR(50) NOT NULL,
                    description TEXT,
                    location_lost VARCHAR(150) NOT NULL,
                    date_lost DATE NOT NULL,
                    reporter_name VARCHAR(100) NOT NULL,
                    contact_info VARCHAR(100) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )""");

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS found_items (
                    item_id INT AUTO_INCREMENT PRIMARY KEY,
                    item_name VARCHAR(100) NOT NULL,
                    category VARCHAR(50) NOT NULL,
                    description TEXT,
                    location_found VARCHAR(150) NOT NULL,
                    date_found DATE NOT NULL,
                    finder_name VARCHAR(100) NOT NULL,
                    contact_info VARCHAR(100) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )""");

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS users (
                    user_id INT AUTO_INCREMENT PRIMARY KEY,
                    username VARCHAR(50) NOT NULL UNIQUE,
                    password_hash VARCHAR(255) NOT NULL,
                    role VARCHAR(20) DEFAULT 'Admin'
                )""");

            stmt.executeUpdate("INSERT IGNORE INTO users (username, password_hash) "
                             + "VALUES ('admin', 'admin123')");

            System.out.println("Database and tables created!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}