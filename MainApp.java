package com.supermarket.ui;

import com.supermarket.manager.ProductManager;
import com.supermarket.model.Product;
import com.supermarket.model.Activity;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class MainApp {
    private static final ProductManager productManager = new ProductManager();
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        try (scanner) {
            productManager.loadFromFile();
            
            System.out.println("========================================");
            System.out.println("  SUPERMARKET MANAGEMENT SYSTEM");
            System.out.println("========================================");
            
            boolean running = true;
            
            while (running) {
                displayMenu();
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1 -> createProduct();
                    case 2 -> displayAllProducts();
                    case 3 -> deleteProduct();
                    case 4 -> addActivity();
                    case 5 -> displaySortedActivities();
                    case 6 -> {
                        productManager.saveToFile();
                        System.out.println("\nData saved! Thank you for using the system!");
                        running = false;
                    }
                    default -> System.out.println("\nInvalid choice! Please try again.");
                }
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("MAIN MENU");
        System.out.println("========================================");
        System.out.println("1. Create a new product");
        System.out.println("2. Display all products");
        System.out.println("3. Delete a product");
        System.out.println("4. Add activity to product");
        System.out.println("5. Display sorted activities of a product");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }
    
    private static void createProduct() {
        System.out.println("\n--- CREATE NEW PRODUCT ---");
        
        String id = getStringInput("Enter Product ID: ");
        String name = getStringInput("Enter Product Name: ");
        int quantity = getIntInput("Enter Initial Quantity: ");
        
        if (quantity < 0) {
            System.out.println("Error: Quantity cannot be negative!");
            return;
        }
        
        Product product = new Product(id, name, LocalDate.now(), quantity);
        
        if (productManager.addProduct(product)) {
            System.out.println("Success: Product created successfully!");
            System.out.println(product);
        } else {
            System.out.println("Error: Product with this ID already exists!");
        }
    }
    
    private static void displayAllProducts() {
        System.out.println("\n--- ALL PRODUCTS ---");
        
        ArrayList<Product> products = productManager.getAllProducts();
        
        if (products.isEmpty()) {
            System.out.println("No products in the system.");
            return;
        }
        
        System.out.println("Total Products: " + products.size());
        System.out.println("----------------------------------------");
        
        for (Product product : products) {
            System.out.println(product);
        }
    }
    
    private static void deleteProduct() {
        System.out.println("\n--- DELETE PRODUCT ---");
        
        String id = getStringInput("Enter Product ID to delete: ");
        
        if (productManager.deleteProduct(id)) {
            System.out.println("Success: Product deleted successfully!");
        } else {
            System.out.println("Error: Product not found!");
        }
    }
    
    private static void addActivity() {
        System.out.println("\n--- ADD ACTIVITY ---");
        
        String productId = getStringInput("Enter Product ID: ");
        Product product = productManager.getProduct(productId);
        
        if (product == null) {
            System.out.println("Error: Product not found!");
            return;
        }
        
        System.out.println("Current Product: " + product);
        System.out.println("\nActivity Types:");
        System.out.println("1. AddToStock");
        System.out.println("2. RemoveFromStock");
        
        int activityType = getIntInput("Choose activity type (1 or 2): ");
        String activityName;
        
        switch (activityType) {
            case 1 -> activityName = "AddToStock";
            case 2 -> activityName = "RemoveFromStock";
            default -> {
                System.out.println("Error: Invalid activity type!");
                return;
            }
        }
        
        String activityId = getStringInput("Enter Activity ID: ");
        int quantity = getIntInput("Enter Quantity: ");
        
        if (quantity < 0) {
            System.out.println("Error: Quantity cannot be negative!");
            return;
        }
        
        Activity activity = new Activity(activityId, activityName, quantity, LocalDate.now());
        
        if (productManager.addActivityToProduct(productId, activity)) {
            System.out.println("Success: Activity added successfully!");
            System.out.println("Updated Product: " + productManager.getProduct(productId));
        } else {
            System.out.println("Error: Cannot add activity. Check quantity or product state.");
        }
    }
    
    private static void displaySortedActivities() {
        System.out.println("\n--- SORTED ACTIVITIES ---");
        
        String productId = getStringInput("Enter Product ID: ");
        Product product = productManager.getProduct(productId);
        
        if (product == null) {
            System.out.println("Error: Product not found!");
            return;
        }
        
        System.out.println("Product: " + product);
        
        Activity[] activities = productManager.getSortedActivities(productId);
        
        if (activities == null || activities.length == 0) {
            System.out.println("No activities found for this product.");
            return;
        }
        
        System.out.println("\nActivities (sorted by quantity):");
        System.out.println("----------------------------------------");
        
        for (int i = 0; i < activities.length; i++) {
            System.out.println((i + 1) + ". " + activities[i]);
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            }
        }
    }
}