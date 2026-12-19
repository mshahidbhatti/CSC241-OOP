import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String args[])throws IOException {


        ArrayList<Product> products=new ArrayList<>();
        products.add(new ElectronicProduct("001","LED",500,true,10));
        products.add(new ElectronicProduct("002","QLED",700,true,12));
        products.add(new GroceryProduct("003","Sugar",200, false,LocalDate.now().plusDays(30)));
        products.add(new GroceryProduct("004","Detergent",200, false,LocalDate.now().plusDays(30)));
        File file=new File("data.ser");
        FileOutputStream fileOutputStream=new FileOutputStream(file);
        ObjectOutputStream objectOutputStream=new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(products);
        objectOutputStream.close();
        fileOutputStream.close();




    }
}
