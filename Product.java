package com.supermarket.model;

import com.supermarket.datastructures.CustomQueue;
import java.time.LocalDate;

public class Product {
    private String productId;
    private String productName;
    private LocalDate productEntryDate;
    private int productQuantity;
    private final CustomQueue<Activity> activities;
    
    public Product(String productId, String productName, LocalDate productEntryDate, int productQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.productEntryDate = productEntryDate;
        this.productQuantity = productQuantity;
        this.activities = new CustomQueue<>();
    }
    
    public String getProductId() {
        return productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public LocalDate getProductEntryDate() {
        return productEntryDate;
    }
    
    public int getProductQuantity() {
        return productQuantity;
    }
    
    public void setProductId(String productId) {
        this.productId = productId;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public void setProductEntryDate(LocalDate productEntryDate) {
        this.productEntryDate = productEntryDate;
    }
    
    public void setProductQuantity(int productQuantity) {
        if (productQuantity >= 0) {
            this.productQuantity = productQuantity;
        }
    }
    
    public void addActivity(Activity activity) {
        if (activity != null) {
            activities.enqueue(activity);
            
            if (activity.getActivityName().equals("AddToStock")) {
                this.productQuantity += activity.getActivityQuantity();
            } else if (activity.getActivityName().equals("RemoveFromStock")) {
                if (this.productQuantity >= activity.getActivityQuantity()) {
                    this.productQuantity -= activity.getActivityQuantity();
                }
            }
        }
    }
    
    public Activity[] getActivities() {
        if (activities.isEmpty()) {
            return new Activity[0];
        }
        
        Object[] tempArray = activities.toArray();
        if (tempArray == null) {
            return new Activity[0];
        }
        
        Activity[] result = new Activity[tempArray.length];
        for (int i = 0; i < tempArray.length; i++) {
            result[i] = (Activity) tempArray[i];
        }
        return result;
    }
    
    @Override
    public String toString() {
        return "Product{ID='" + productId + "', Name='" + productName + "', EntryDate=" + productEntryDate + ", Quantity=" + productQuantity + "}";
    }
}