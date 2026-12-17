import java.io.*;

public class Util {

    public static void writeToFile(File file, String content){
        try {
            BufferedWriter bw=new BufferedWriter(new FileWriter(file,true));
            bw.write(content);
            bw.newLine();
            bw.close();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



    public static String readFromFile(File file){
        StringBuilder content=new StringBuilder();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while((line= reader.readLine())!=null){
                content.append(line+"\n");
            }

        }
        catch (FileNotFoundException e) {

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return content.toString();
    }


    public static void saveObjectToFile(File file, UserManager userManager){
        try {
            FileOutputStream fileOutputStream=new FileOutputStream(file);
            ObjectOutputStream objectOutputStream=new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(userManager);
            objectOutputStream.close();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {

        }
    }


    public static UserManager loadObjectFromFile(File file){
        UserManager userManager=new UserManager();
        try{
            FileInputStream fileInputStream=new FileInputStream(file);
            ObjectInputStream ooin=new ObjectInputStream(fileInputStream);
            userManager=(UserManager) ooin.readObject();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return userManager;

    }


}
