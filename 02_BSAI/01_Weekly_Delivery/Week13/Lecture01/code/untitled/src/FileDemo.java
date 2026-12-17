import java.io.*;

public class FileDemo {
    public static void main(String[] args) {






        UserManager userManager2 = Util.loadObjectFromFile(new File("newuser.abc"));
        for (NewUser newUser: userManager2.list)
            System.out.println(newUser);


        Util.saveObjectToFile(new File("newuser.abc"),userManager2);



    }
}
