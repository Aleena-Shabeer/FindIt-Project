import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;

public class ReportLostPanel extends ReportPanel {
    public ReportLostPanel(MainFrame frame) {
        super(frame, "Report Lost Item", "Location Lost", "Date Lost", "Reporter Name");
    }

    @Override
    protected Item createItem(String name, String category, String description,
                              String contact, String location, LocalDate date, String person) {
        // ID 0 for now: the database assigns the real one
        return new LostItem(0, name, category, description, contact,
                location, date, person);
    }

    @Override
    protected String save(Item item) throws SQLException {
        LostItem lost = (LostItem) item;
        int id = insert("INSERT INTO lost_items (item_name, category, description, location_lost, "
                + "date_lost, reporter_name, contact_info) VALUES (?, ?, ?, ?, ?, ?, ?)",
                lost.getItemName(), lost.getCategory(), lost.getDescription(),
                lost.getLocationLost(), Date.valueOf(lost.getDateLost()), lost.getReporterName(),
                lost.getContactInfo());
        return "L-" + id;
    }
}
