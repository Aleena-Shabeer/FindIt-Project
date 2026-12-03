
import java.time.LocalDate;

public class LostItem extends Item {

    private String locationLost;
    private LocalDate dateLost;
    private String reporterName;

    public LostItem(int itemId, String itemName, String category,
                    String description, String contactInfo,
                    String locationLost, LocalDate dateLost,
                    String reporterName) {

        super(itemId, itemName, category, description, contactInfo);

        this.locationLost = locationLost;
        this.dateLost = dateLost;
        this.reporterName = reporterName;
    }

    public String getLocationLost() {
        return locationLost;
    }

    public LocalDate getDateLost() {
        return dateLost;
    }

    public String getReporterName() {
        return reporterName;
    }
}
