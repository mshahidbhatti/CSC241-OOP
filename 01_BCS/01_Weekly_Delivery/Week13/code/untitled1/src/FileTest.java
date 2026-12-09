import java.io.*;

public class FileTest {
    public static void main(String[] args) throws IOException {


        File file = new File("data.bcs");
        writeText(file, "admin admin1");

        System.out.println(readText(file));










    }

    public static void writeText(File file, String content) throws IOException {

        FileWriter fw = new FileWriter(file,true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(content);
        bw.newLine();

        bw.close();
        fw.close();

    }


    public static String readText(File file) throws IOException {

        FileReader fr = new FileReader(file);
        BufferedReader br = new BufferedReader(fr);
        String line = "";
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        return line;
    }
}
