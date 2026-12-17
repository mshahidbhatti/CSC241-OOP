import java.io.*;


public class FilesDemo {
    public static void main(String[] args) {

        File file=new File("data.txt");
        Util.writeToFile(file,"username2 pasword2");

        String str=Util.readFromFile(file);

        String []users=str.split("\n");
        String username=users[0];
        System.out.println(username.split(" ")[0]);
        User userList[]=new User[100];
        userList[0]=new User(username.split(" ")[0],username.split(" ")[1]);


    }



}
