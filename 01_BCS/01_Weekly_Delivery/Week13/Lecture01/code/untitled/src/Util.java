import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Util {





    public static ArrayList<Product>  loadData(File f){
        ArrayList<Product> list=new ArrayList<>();

        try {
            FileInputStream fin=new FileInputStream(f);
            ObjectInputStream objectInputStream=new ObjectInputStream(fin);
            list= (ArrayList<Product>) objectInputStream.readObject();
        }
        catch (IOException e){

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
