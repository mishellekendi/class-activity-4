import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Inventory myInventory = new Inventory();

        myInventory.loadFromFile();

        System.out.println("=== Motor Part Shop System ===");

        try {
            System.out.print("Enter Part ID: ");
            String id = input.nextLine();

            System.out.print("Enter Part Name: ");
            String name = input.nextLine();

            System.out.print("Enter Price: ");
            double price = Double.parseDouble(input.nextLine());

            EnginePart newPart = new EnginePart(id, name, price, 12);
            myInventory.addPart(newPart);
            
            System.out.println("\nSUCCESS: Part added to system!");

        } catch (NumberFormatException e) {

            System.out.println("\nERROR: Price must be a number!");
        } finally {
            myInventory.saveToFile();
            input.close();
            System.out.println("System closed and data saved.");
        }
    }
}