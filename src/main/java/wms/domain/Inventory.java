package wms.domain;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<Product, StockItem> stock = new HashMap<Product, StockItem>();
    public void addProduct(Product p, int qty) {
        stock.putIfAbsent(p, new StockItem(qty));
    }
    public StockItem getStockItem(Product p){
        return stock.getOrDefault(p, new StockItem(0));
    }
    public void addInsideStk(Product p, int qty) {
        stock.putIfAbsent(p, new StockItem(0));
        stock.get(p).addInsideStk(qty);
    }
    public void addOrderedStk(Product p, int qty) {
        stock.putIfAbsent(p, new StockItem(0));
        stock.get(p).addOrderedstk(qty);
    }
    public void pick(Product p, int qty ) {
        stock.putIfAbsent(p, new StockItem(0));
        stock.get(p).pick(qty);
    }
}
