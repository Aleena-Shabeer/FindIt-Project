
import java.time.LocalDate;
public class FoundItem extends Item {

    private String locationFound;
    private LocalDate dateFound;
    private String finderName;

    public FoundItem(int itemId, String itemName, String category,
                     String description, String contactInfo,
                     String locationFound, LocalDate dateFound,
                     String finderName) {

        super(itemId, itemName, category, description, contactInfo);

        this.locationFound = locationFound;
        this.dateFound = dateFound;
        this.finderName = finderName;
    }

    public String getLocationFound() {
        return locationFound;
    }

    public LocalDate getDateFound() {
        return dateFound;
    }

    public String getFinderName() {
        return finderName;
    }
}
