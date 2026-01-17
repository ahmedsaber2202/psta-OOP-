package wms.domain;

import java.util.Objects;

public class Warehouse {
    private final String id;
    private final String Name;
    private final String Location;
    private final Inventory inventory = new Inventory();

    public Warehouse(String id, String Name, String Location) {
        this.id = id;
        this.Name = Name;
        this.Location = Location;
    }
    public String getId() {
        return id;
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

    public StockItem getStockItem(Product p) {
        return inventory.getStockItem(p);
    }

    public int avaliableOf(Product p) {
        return inventory.avaliableOf(p);
    }

    @Override
    public String toString() {
        return "Warehouse [Id=" + id + ", Name=" + Name + ", Location=" + Location + ", inventory=" + inventory + "]";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Warehouse)) return false;
        Warehouse that = (Warehouse) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
