import java.io.*;

public class Util {

    public static void writeToFile(File dataStore,
                                   StoreManager storeManager)
            throws IOException {

        try (FileOutputStream fos =
                     new FileOutputStream(dataStore);
             ObjectOutputStream oos =
                     new ObjectOutputStream(fos)) {

            oos.writeObject(storeManager);
            System.out.println("Data saved successfully.");
        }
    }

    public static StoreManager readFromFile(File dataStore)
            throws IOException, ClassNotFoundException {

        // First execution or empty file
        if (!dataStore.exists() || dataStore.length() == 0) {
            System.out.println("Creating a new store.");
            return new StoreManager();
        }

        // Subsequent executions
        try (FileInputStream fis =
                     new FileInputStream(dataStore);
             ObjectInputStream ois =
                     new ObjectInputStream(fis)) {

            StoreManager storeManager =
                    (StoreManager) ois.readObject();

            System.out.println("Data loaded successfully.");

            return storeManager;
        }
    }
}