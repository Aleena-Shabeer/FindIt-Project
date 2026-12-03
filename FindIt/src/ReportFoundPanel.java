import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;

public class ReportFoundPanel extends ReportPanel {
    public ReportFoundPanel(MainFrame frame) {
        super(frame, "Report Found Item", "Location Found", "Date Found", "Finder Name");
    }

    @Override
    protected Item createItem(String name, String category, String description,
                              String contact, String location, LocalDate date, String person) {
        // ID 0 for now: the database assigns the real one
        return new FoundItem(0, name, category, description, contact,
                location, date, person);
    }

    @Override
    protected String save(Item item) throws SQLException {
        FoundItem found = (FoundItem) item;
        int id = insert("INSERT INTO found_items (item_name, category, description, location_found, "
                + "date_found, finder_name, contact_info) VALUES (?, ?, ?, ?, ?, ?, ?)",
                found.getItemName(), found.getCategory(), found.getDescription(),
                found.getLocationFound(), Date.valueOf(found.getDateFound()), found.getFinderName(),
                found.getContactInfo());
        return "F-" + id;
    }
}
