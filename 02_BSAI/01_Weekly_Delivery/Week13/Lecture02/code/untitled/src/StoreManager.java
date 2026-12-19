import java.io.Serializable;
import java.util.ArrayList;

public class StoreManager implements Serializable {

    ArrayList<Product> products=new ArrayList<>();


    public StoreManager() {
    }


    public void addProduct(Product product){

        products.add(product);

    }

    public boolean searchProduct(Product product){
        return products.contains(product);
    }









}
