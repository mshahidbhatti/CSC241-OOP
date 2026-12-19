import java.io.Serializable;
import java.util.Comparator;

public class ElectronicProduct extends Product implements Serializable, Comparator<Product> {
    int warrantyMonths;

    public ElectronicProduct(String id, String name, double price, boolean isTaxable, int warrantyMonths) {
        super(id, name, price, isTaxable);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calPrice(){
        return price+price*0.1;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String toString() {
        return String.format("%s %d",super.toString(),warrantyMonths);
    }



}
