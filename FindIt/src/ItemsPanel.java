
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ItemsPanel extends JPanel {

    private JTable lostTable;
    private JTable foundTable;

    private DefaultTableModel lostModel;
    private DefaultTableModel foundModel;

    private JTextField searchField;
    private Frame parent;

    public ItemsPanel(Frame parent) {

        this.parent = parent;
        setLayout(new BorderLayout());

        // Search bar
        JPanel topPanel = new JPanel();

        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");

        topPanel.add(new JLabel("Search Items:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(refreshButton);

        add(topPanel, BorderLayout.NORTH);

        // Lost items table
        lostModel = new DefaultTableModel(
            new String[]{"Report ID", "Item Name", "Category",
                         "Description", "Location Lost", "Date Lost",
                         "Reporter", "Contact"}, 0);

        lostTable = new JTable(lostModel);

        // Found items table
        foundModel = new DefaultTableModel(
            new String[]{"Report ID", "Item Name", "Category",
                         "Description", "Location Found", "Date Found",
                         "Finder", "Contact"}, 0);

        foundTable = new JTable(foundModel);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Lost Items", new JScrollPane(lostTable));
        tabs.addTab("Found Items", new JScrollPane(foundTable));

        add(tabs, BorderLayout.CENTER);

        // Admin controls
        add(new AdminControls(parent, this::refreshTables),
            BorderLayout.SOUTH);

        // Button actions
        searchButton.addActionListener(e -> searchItems());
        refreshButton.addActionListener(e -> {
            searchField.setText("");
            refreshTables();
        });

        searchField.addActionListener(e -> searchItems());

        refreshTables();
    }

    // Load all items from the database
    public void refreshTables() {
        loadLostItems("");
        loadFoundItems("");
    }

    // Load lost items
   
private void loadLostItems(String search) {

    lostModel.setRowCount(0);

    String sql;

    boolean searchingByID = search.matches("(?i)L-\\d+");

    if (searchingByID) {
        sql = "SELECT * FROM lost_items WHERE item_id = ?";
    } else {
        // Ignore found-item IDs in the lost items table
        if (search.matches("(?i)F-\\d+")) {
            return;
        }

        sql = "SELECT * FROM lost_items WHERE "
            + "item_name LIKE ? OR category LIKE ? OR "
            + "description LIKE ? OR location_lost LIKE ? OR "
            + "reporter_name LIKE ? OR contact_info LIKE ?";
    }

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        if (searchingByID) {
            ps.setInt(1, Integer.parseInt(search.substring(2)));
        } else {
            for (int i = 1; i <= 6; i++) {
                ps.setString(i, "%" + search + "%");
            }
        }

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lostModel.addRow(new Object[]{
                "L-" + rs.getInt("item_id"),
                rs.getString("item_name"),
                rs.getString("category"),
                rs.getString("description"),
                rs.getString("location_lost"),
                rs.getDate("date_lost"),
                rs.getString("reporter_name"),
                rs.getString("contact_info")
            });
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Error loading lost items: " + e.getMessage());
    }
}

    // Load found items
    
private void loadFoundItems(String search) {

    foundModel.setRowCount(0);

    String sql;

    boolean searchingByID = search.matches("(?i)F-\\d+");

    if (searchingByID) {
        sql = "SELECT * FROM found_items WHERE item_id = ?";
    } else {
        // Ignore lost-item IDs in the found items table
        if (search.matches("(?i)L-\\d+")) {
            return;
        }

        sql = "SELECT * FROM found_items WHERE "
            + "item_name LIKE ? OR category LIKE ? OR "
            + "description LIKE ? OR location_found LIKE ? OR "
            + "finder_name LIKE ? OR contact_info LIKE ?";
    }

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        if (searchingByID) {
            ps.setInt(1, Integer.parseInt(search.substring(2)));
        } else {
            for (int i = 1; i <= 6; i++) {
                ps.setString(i, "%" + search + "%");
            }
        }

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            foundModel.addRow(new Object[]{
                "F-" + rs.getInt("item_id"),
                rs.getString("item_name"),
                rs.getString("category"),
                rs.getString("description"),
                rs.getString("location_found"),
                rs.getDate("date_found"),
                rs.getString("finder_name"),
                rs.getString("contact_info")
            });
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Error loading found items: " + e.getMessage());
    }
}


    // Search both tables
    private void searchItems() {

        String search = searchField.getText().trim();

        loadLostItems(search);
        loadFoundItems(search);
    }
}
