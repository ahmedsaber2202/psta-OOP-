package wms.domain;
import wms.Exceptions.InsufficentStockException;

import java.util.HashMap;
import java.util.Map;
public class StockItem {
    private int insideStk;
    private int orderedstk;
    public StockItem(int insideStk) {
        this.insideStk = insideStk;
        this.orderedstk = 0;
    }

    public int getInsideStk() {
        return insideStk;
    }
    public int getOrderedstk() {
        return orderedstk;
    }
    public int getAvaliableStk() {
        return (insideStk - orderedstk);
    }
    public void addInsideStk (int qty) {
        insideStk += qty;
    }
    public void addOrderedstk (int qty) {
        if (getAvaliableStk() < qty) throw new InsufficentStockException("not enough avaliable stock");
        orderedstk += qty;
    }
    public void reAddOrderedStock (int qty)
    {
        if (orderedstk < qty) throw new IllegalArgumentException("can not readd stock more than ordered");
        orderedstk -= qty;
    }
    public void pick (int qty)
    {
        if (orderedstk < qty) throw new IllegalArgumentException("can not pick stock more than ordered");
        if (insideStk < qty) throw new InsufficentStockException("not enough stock");
        orderedstk -= qty;
        insideStk -= qty;
    }
}
