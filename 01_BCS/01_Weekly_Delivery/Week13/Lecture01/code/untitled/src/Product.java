import java.io.Serializable;
import java.util.Comparator;
import java.util.List;

public abstract class Product implements Serializable, Comparator<Product> {
    String id;
    String name;
    double price;
    boolean isTaxable;


    public Product(String id, String name, double price, boolean isTaxable) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.isTaxable = isTaxable;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format(" %s %s %.2f", id,name,price);
    }

    @Override
    public int compare(Product o1, Product o2) {
        int f=0;
        if(o1.getPrice()<o2.getPrice())
            f=1;
        if(o1.getPrice()==o2.getPrice())
            f=0;
        if(o1.getPrice()>o2.getPrice())
            f=-1;
        return  f;
    }

    public abstract double calPrice();
}
