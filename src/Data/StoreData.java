package Data;
import com.google.gson.*;
import java.io.*;
import java.util.ArrayList;

// Saves the users and groups into one file and loads them. Can reread and edit this file.
public class StoreData {

    private static final String fileName = "data.json";

    public static class SaveData {
        // All the users saved in the file
        public ArrayList<User> savedUsers = new ArrayList<>();
        // All groups saved in the file
        public ArrayList<Group> savedGroups = new ArrayList<>();
    }

    // Saves all users and groups to data.json and writes it into the file
    public static void saveAndStore(ArrayList<User> users, ArrayList<Group> groups) {
        SaveData data = new SaveData();
        data.savedUsers = users;
        data.savedGroups = groups;

        try (FileWriter out = new FileWriter(fileName)) {
            dataStorer.toJson(data, out);
        } 
        catch (IOException e){
            IO.println("Couldn't save the data.");
        }
    }

    /**
     * Reads the data.json and gets the Save Data object from it.
     * Reversing saveAndStore()
     */
    public static SaveData loadAndRead() {
        File file = new File(fileName);
        if (!file.exists()) {
            return new SaveData();
        }

        try (FileReader in = new FileReader(file)) {
            SaveData data = dataStorer.fromJson(in, SaveData.class);
            if (data == null) {
                return new SaveData();  
            }
            if (data.savedUsers == null) {
                data.savedUsers = new ArrayList<>();
            }
            if (data.savedGroups == null) {
                data.savedGroups = new ArrayList<>();
            }
            return data;
        } 
        catch (IOException | JsonParseException e) {
            IO.println("File data couldn't be read. Resetting data.");
            return new SaveData();
        }
    }
    private static final Gson dataStorer = new Gson();
}