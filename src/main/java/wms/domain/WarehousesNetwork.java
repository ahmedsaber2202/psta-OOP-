package wms.domain;

import java.util.LinkedHashSet;
import java.util.Set;

public class WarehousesNetwork {
    private final Set<Warehouse> warehouses = new LinkedHashSet<>();

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }
    public Set<Warehouse> getWarehouses()
    {
        return warehouses;
    }
}
