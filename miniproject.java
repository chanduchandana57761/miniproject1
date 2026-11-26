import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class miniproject {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        HashMap<Integer, Integer> inventory = new HashMap<>();
        HashMap<Integer, String> products = new HashMap<>();
        HashSet<String> categories = new HashSet<>();
        LinkedHashSet<String> recentProducts = new LinkedHashSet<>();

        inventory.put(101, 10);
        products.put(101, "Laptop");
        recentProducts.add("Laptop");

        categories.add("Electronics");
        categories.add("Accessories");
        categories.add("Furniture");
        categories.add("Clothing");

        System.out.print("Enter Your Choice: ");
        int choice = input.nextInt();

        if (choice == 8) {
            System.out.println("\n--------- PRODUCT CATEGORIES ---------\n");
            System.out.println(categories);
            System.out.println("Total Unique Categories: " + categories.size());
        } else if (choice == 9) {
            TreeSet<String> sortedCategories = new TreeSet<>(categories);
            System.out.println("\n--------- SORTED CATEGORIES ----------\n");
            System.out.println(sortedCategories);
        } else if (choice == 5) {
            System.out.print("Enter Product ID: ");
            int id = input.nextInt();
            System.out.print("Enter Quantity Sold: ");
            int sold = input.nextInt();

            if (inventory.containsKey(id) && inventory.get(id) >= sold) {
                inventory.put(id, inventory.get(id) - sold);
                System.out.println("Sale Completed Successfully!");
                System.out.println("Product ID: " + id);
                System.out.println("Remaining Quantity: " + inventory.get(id));
            } else {
                System.out.println("Product not found or insufficient stock.");
            }
        }

        input.close();
    }
}