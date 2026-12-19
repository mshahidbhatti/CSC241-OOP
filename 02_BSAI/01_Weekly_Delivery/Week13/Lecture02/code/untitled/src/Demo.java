import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collections;

public class Demo {
    public static void main(String[] args)
            throws IOException, ClassNotFoundException {
        File file=new File("data.ser");
       // file.createNewFile();
        StoreManager storeManager = Util.readFromFile(file);

        Product p1=new ElectronicProduct("001","led",700,12,true);
        Product p2=new GroceryProduct("002","Brush",400, LocalDate.now().plusDays(7));

        storeManager.addProduct(p1);
        storeManager.addProduct(p2);

        Util.writeToFile(file,storeManager);




       for(Product p:storeManager.products){
           System.out.println(p);
       }

        Product p3=new ElectronicProduct("001","Surf",200,12,true);

        if (!storeManager.searchProduct(p1)) {
            storeManager.addProduct(p1);
        }

        if (!storeManager.searchProduct(p2)) {
            storeManager.addProduct(p2);
        }

        storeManager.products.sort(p1);

        for(Product p:storeManager.products){
            System.out.println(p);
        }

       // Collections.sort();
        //@NotNull List<? extends Object> list, @Nullable Comparator<? super Object> c



    }
}
