import java.io.File;
import java.io.FileFilter;
import java.io.Serializable;
import java.util.ArrayList;

public class StoreManager implements Serializable {

    File file;
    ArrayList<Product> products=new ArrayList<>();

    StoreManager(){
        file=new File("data.ser");
        products=Util.loadData(file);
    }
    public void addProduct(Product p){
        products.add(p);
    }

    public boolean searchByID(String id){
        boolean f=false;
        for (Product p:products)
            if(p.id.equals(id))
                f=true;
        return f;
    }


    public void displayProducts(){
        for(Product p:products)
            System.out.println(p);
    }

}
