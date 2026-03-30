import java.util.ArrayList; 
import java.io.*;           
import java.util.Scanner;

public class Inventory {
    // This is your "Collection"
    private ArrayList<Part> partsList = new ArrayList<>();

    public void addPart(Part part) {
        partsList.add(part);
    }

    // NEW: Method to save data to a file
    public void saveToFile() {
        try {
            FileWriter writer = new FileWriter("inventory.txt");
            for (Part p : partsList) {
                writer.write(p.getPartID() + "," + p.getName() + "," + p.getPrice() + "\n");
            }
            writer.close();
            System.out.println("Inventory saved to file!");
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    // NEW: Method to load data from a file
    public void loadFromFile() {
        try {
            File file = new File("inventory.txt");
            if (file.exists()) {
                Scanner reader = new Scanner(file);
                while (reader.hasNextLine()) {
                    System.out.println("Loading: " + reader.nextLine());
                }
                reader.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found.");
        }
    }
}