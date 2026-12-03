import java.sql.*;

public class ItemAdminDAO {

    // reportId looks like "L-3" (lost item 3) or "F-7" (found item 7).
    // Returns true if a report was deleted, false if no report had that ID.
    // Throws IllegalArgumentException if the format is wrong or the user isn't an admin.
    public boolean deleteReport(String reportId) {
        if (!Session.isAdmin()) {
            throw new IllegalArgumentException("Only administrators can remove reports.");
        }

        String id = reportId.trim().toUpperCase();
        if (!id.matches("[LF]-\\d+")) {
            throw new IllegalArgumentException("Report ID must look like L-3 or F-7.");
        }

        // table name comes from our own check above, never from raw user text
        String table = id.startsWith("L") ? "lost_items" : "found_items";
        int num = Integer.parseInt(id.substring(2));

        String sql = "DELETE FROM " + table + " WHERE item_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, num);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new IllegalArgumentException("Database error: " + e.getMessage());
        }
    }
}
