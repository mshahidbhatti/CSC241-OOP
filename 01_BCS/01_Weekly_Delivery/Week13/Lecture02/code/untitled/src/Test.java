import java.io.*;
import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {


        User user1=new User("user1","password1");
        ArrayList<User> users=new ArrayList<>();
        users.add(user1);
        users.add(user1);
        users.add(user1);


        File file=new File("data.abc");
        try {


            FileOutputStream fout = new FileOutputStream(file);
            ObjectOutputStream oout = new ObjectOutputStream(fout);
            oout.writeObject(users);
            oout.close();
            fout.close();
        }
        catch (Exception e){

        }

        try {
            FileInputStream fin=new FileInputStream(file);
            ObjectInputStream oin=new ObjectInputStream(fin);
            Object o= oin.readObject();
           // User temp=(User) o;

            ArrayList<User> users2=(ArrayList<User>)o;
            System.out.println(users2);
            fin.close();
            oin.close();
        }
        catch (IOException | ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
}
