import java.time.LocalDate;

public class GroceryProduct extends Product {
    LocalDate expiryDate;

    public GroceryProduct(String id, String name, double price, LocalDate expiryDate) {
        super(id, name, price);
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public double calculatePrice() {
        return getPrice();
    }

    @Override
    public String toString() {
        return "GroceryProduct{" +
                "expiryDate=" + expiryDate +
                ", id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public int compareTo(Product o) {
        return 0;
    }
}
