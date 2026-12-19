import java.io.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Demo2 {
    public static void main(String[] args) throws IOException,ClassNotFoundException {
        File file=new File("data.ser");
        FileInputStream fileInputStream=new FileInputStream(file);
        ObjectInputStream objectInputStream=new ObjectInputStream(fileInputStream);

        ArrayList<Product> list=(ArrayList<Product>) objectInputStream.readObject();

        for(Product temp:list)
            System.out.println(temp);


      //  list.sort((e1,e2)->{return e1.price>e2.price?-1:1;});
      //  Collections.sort(new Product("","",0,true,4));
      //  list.sort(new SortByName());
        list.sort((a,b)->a.name.compareTo(b.name));
       // //@NotNull List<? extends Object> list, @Nullable Comparator<? super Object> c
        for(Product temp:list)
            System.out.println(temp);



        objectInputStream.close();
        fileInputStream.close();

    }
}
