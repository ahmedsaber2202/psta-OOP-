package wms.domain;

public class Warehouse {
    private final String Id;
    private final String Name;
    private final String Location;
    private final Inventory inventory = new Inventory();

    public Warehouse(String Id, String Name, String Location) {
        this.Id = Id;
        this.Name = Name;
        this.Location = Location;
    }
    public String getId() {
        return Id;
    }
    public String getName() {
        return Name;
    }
    public String getLocation() {
        return Location;
    }
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public String toString() {
        return "Warehouse [Id=" + Id + ", Name=" + Name + ", Location=" + Location + "]";
    }
}
