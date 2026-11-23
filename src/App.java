import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class App {
    record Ping(String msg, double amount) {}

    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        System.out.println(gson.toJson(new Ping("setup works", 12.50)));
    }
}