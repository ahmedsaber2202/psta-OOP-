package wms.domain;
import java.util.Objects;
public class Product implements Comparable<Product> {
    private  String name;
    private final String sku;
    private final String id;
public Product(String name, String id, String sku)
    {
    this.name = name;
    this.sku = sku;
    this.id = id;
    }
    public String getName () { return name;}

    public String getId() { return id;}

    public String getSku() { return sku;}

    public void setName(String name)
    {
        this.name = name;
    }
    @Override
    public int compareTo(Product other) {
        return this.sku.compareToIgnoreCase(other.sku);
    }
    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }
    @Override
    public int hashCode() {
    return Objects.hash(id);
    }
    @Override
    public String toString()
    {
        return "product(id= '" + id + "', name= '" + name + "', sku= '" + sku + "')";
    }
}
