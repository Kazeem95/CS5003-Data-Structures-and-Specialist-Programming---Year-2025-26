package com.supermarket.manager;

import com.supermarket.model.Product;
import com.supermarket.model.Activity;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileManager {
    private static final String PRODUCTS_FILE = "products.txt";
    
    public static void saveProducts(ArrayList<Product> products) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PRODUCTS_FILE))) {
            for (Product product : products) {
                writer.println(product.getProductId() + "," + 
                              product.getProductName() + "," + 
                              product.getProductEntryDate() + "," + 
                              product.getProductQuantity());
                
                Activity[] activities = product.getActivities();
                if (activities != null && activities.length > 0) {
                    for (Activity activity : activities) {
                        writer.println("ACTIVITY," + 
                                      product.getProductId() + "," +
                                      activity.getActivityId() + "," + 
                                      activity.getActivityName() + "," + 
                                      activity.getActivityQuantity() + "," + 
                                      activity.getActivityDate());
                    }
                }
            }
            System.out.println("Data saved successfully to " + PRODUCTS_FILE);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    public static ArrayList<Product> loadProducts() {
        ArrayList<Product> products = new ArrayList<>();
        File file = new File(PRODUCTS_FILE);
        
        if (!file.exists()) {
            System.out.println("No saved data found. Starting fresh.");
            return products;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            Product currentProduct = null;
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                
                if (parts[0].equals("ACTIVITY")) {
                    if (currentProduct != null && parts.length >= 6) {
                        Activity activity = new Activity(
                            parts[2],
                            parts[3],
                            Integer.parseInt(parts[4]),
                            LocalDate.parse(parts[5])
                        );
                        currentProduct.addActivity(activity);
                    }
                } else if (parts.length >= 4) {
                    if (currentProduct != null) {
                        products.add(currentProduct);
                    }
                    
                    currentProduct = new Product(
                        parts[0],
                        parts[1],
                        LocalDate.parse(parts[2]),
                        Integer.parseInt(parts[3])
                    );
                }
            }
            
            if (currentProduct != null) {
                products.add(currentProduct);
            }
            
            System.out.println("Data loaded successfully! Found " + products.size() + " products.");
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
        
        return products;
    }
}