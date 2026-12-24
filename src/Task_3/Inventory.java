package Task_3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.*;

public class Inventory {
    static Map<String, Item> inventory = new HashMap<>();

    static void addItem(Item item) {
        inventory.put(item.code, item);
    }

    static void displaySorted(Comparator<Item> comparator) {
        List<Item> items = new ArrayList<>(inventory.values());
        items.sort(comparator);

        for (Item item : items) {
            System.out.println(item);
        }
    }

    static void lowStockReport() {
        for (Item item : inventory.values()) {
            if (item.quantity < 5) {
                System.out.println(item);
            }
        }
    }

    public static void main(String[] args) {

        addItem(new Item("I101", "Keyboard", 800, 10));
        addItem(new Item("I102", "Mouse", 400, 3));
        addItem(new Item("I103", "Monitor", 9000, 2));
        addItem(new Item("I104", "Headphones", 1200, 8));

        System.out.println("\nSorted by Name:");
        displaySorted(Comparator.comparing(item -> item.name));

        System.out.println("\nSorted by Price:");
        displaySorted(Comparator.comparingDouble(item -> item.price));

        System.out.println("\nSorted by Quantity:");
        displaySorted(Comparator.comparingInt(item -> item.quantity));

        System.out.println("\nLow Stock Report:");
        lowStockReport();
    }
}

