package com.supermarket.manager;

import com.supermarket.model.Product;
import com.supermarket.model.Activity;
import java.util.HashMap;
import java.util.ArrayList;

public class ProductManager {
    private final HashMap<String, Product> products;
    
    public ProductManager() {
        this.products = new HashMap<>();
    }
    
    public boolean addProduct(Product product) {
        if (product == null || products.containsKey(product.getProductId())) {
            return false;
        }
        products.put(product.getProductId(), product);
        return true;
    }
    
    public ArrayList<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }
    
    public boolean deleteProduct(String productId) {
        ArrayList<Product> productList = getAllProducts();
        int index = SearchAlgorithm.linearSearchIndex(productList, productId);
        
        if (index != -1) {
            products.remove(productId);
            return true;
        }
        return false;
    }
    
    public boolean addActivityToProduct(String productId, Activity activity) {
        Product product = products.get(productId);
        
        if (product == null || activity == null) {
            return false;
        }
        
        if (activity.getActivityQuantity() < 0) {
            return false;
        }
        
        if (activity.getActivityName().equals("RemoveFromStock")) {
            if (product.getProductQuantity() < activity.getActivityQuantity()) {
                return false;
            }
        }
        
        product.addActivity(activity);
        return true;
    }
    
    public Activity[] getSortedActivities(String productId) {
        Product product = products.get(productId);
        
        if (product == null) {
            return null;
        }
        
        Activity[] activities = product.getActivities();
        
        if (activities == null || activities.length == 0) {
            return null;
        }
        
        int n = activities.length;
        Activity[] sorted = new Activity[n];
        System.arraycopy(activities, 0, sorted, 0, n);
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted[j].getActivityQuantity() > sorted[j + 1].getActivityQuantity()) {
                    Activity temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        
        return sorted;
    }
    
    public Product getProduct(String productId) {
        return products.get(productId);
    }
    
    public int getProductCount() {
        return products.size();
    }
    
    public void saveToFile() {
        FileManager.saveProducts(getAllProducts());
    }
    
    public void loadFromFile() {
        ArrayList<Product> loadedProducts = FileManager.loadProducts();
        for (Product product : loadedProducts) {
            products.put(product.getProductId(), product);
        }
    }
}