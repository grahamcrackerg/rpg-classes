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
            Scanner fileScanner = new Scanner(new File("save.txt"));
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length != 6) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }

                String type = parts[0];
                String name = parts[1];
                int hp;
                int defense;
                int strength;
                int intel;
                try {
                    hp = Integer.parseInt(parts[2]);
                    defense = Integer.parseInt(parts[3]);
                    strength = Integer.parseInt(parts[4]);
                    intel = Integer.parseInt(parts[5]);
                } catch (NumberFormatException e) {
                    System.out.println("Save file malformed");
                    continue;
                }
                if (type.equals("Rogue")) {
                    combatants.add(new Rogue(name,hp,defense,strength,intel));
                } else if (type.equals("Battlemage")) {
                    combatants.add(new Battlemage(name,hp,defense,strength,intel));
                } else if (type.equals("Necromancer")) {
                    combatants.add(new Necromancer(name,hp,defense,strength,intel));
                } else if (type.equals("Gunslinger")) {
                    combatants.add(new Gunslinger(name,hp,defense,strength,intel));
                } else if (type.equals("Chef")) {
                    combatants.add(new Chef(name,hp,defense,strength,intel));
                } else {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }
                System.out.println(name + " added");
            }
            fileScanner.close();
            if (combatants.isEmpty()) {
                System.out.println("No characters could be loaded");
            } else {
                System.out.println("Save loaded!");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Save file not detected.");
        }
    }
    public static void addCharacter(Combatant c) {
        combatants.add(c);
    }
}
