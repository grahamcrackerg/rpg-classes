import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;
import com.google.gson.*;

public class main {
    static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    static ArrayList<Combatant> combatants = new ArrayList<>();
    void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Combatant dummy = new Dummy("DUMMY",1,0,0,0);

        new CharacterCreator();
    }
    public static void save(String filename) {
        String json = gson.toJson(combatants);
        try {
            FileWriter writer = new FileWriter(filename);
            writer.write(json);
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save party: " + e.getMessage());
        }
    }
    public static void load() {
        try {
            FileReader reader = new FileReader("save.json");
            JsonArray array = JsonParser.parseReader(reader).getAsJsonArray();
            reader.close();
            combatants = new ArrayList<Combatant>();
            for (JsonElement element : array) {
                if (element.isJsonNull()) continue;
                JsonObject obj = element.getAsJsonObject();
                String charClass = obj.get("cname").getAsString();
                if (charClass.equals("Rogue")) {
                    combatants.add(gson.fromJson(obj, Rogue.class));
                } else if (charClass.equals("Necromancer")) {
                    combatants.add(gson.fromJson(obj, Necromancer.class));
                } else if (charClass.equals("Battlemage")) {
                    combatants.add(gson.fromJson(obj, Battlemage.class));
                } else if (charClass.equals("Gunslinger")) {
                    combatants.add(gson.fromJson(obj, Gunslinger.class));
                } else if (charClass.equals("Chef")) {
                    combatants.add(gson.fromJson(obj, Chef.class));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Save file not detected.");
        } catch (IOException e) {
            System.out.println("Could not load party: " + e.getMessage());
        }
    }
    public static void addCharacter(Combatant c) {
        combatants.add(c);
    }
}
