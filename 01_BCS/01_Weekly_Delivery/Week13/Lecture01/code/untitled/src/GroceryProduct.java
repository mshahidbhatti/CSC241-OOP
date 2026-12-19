import java.io.Serializable;
import java.time.LocalDate;

public class GroceryProduct extends Product implements Serializable {
    LocalDate expiryDate;

    public GroceryProduct(String id, String name, double price, boolean isTaxable, LocalDate expiryDate) {
        super(id, name, price, isTaxable);
        this.expiryDate = expiryDate;
    }

    @Override
    public double calPrice() {
        return getPrice();
    }
}
