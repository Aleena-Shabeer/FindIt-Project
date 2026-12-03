
public abstract class Item {

    protected int itemId;
    protected String itemName;
    protected String category;
    protected String description;
    protected String contactInfo;

    public Item(int itemId, String itemName, String category,
                String description, String contactInfo) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.contactInfo = contactInfo;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getContactInfo() {
        return contactInfo;
    }
}
