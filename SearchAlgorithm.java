package com.supermarket.manager;

import com.supermarket.model.Product;
import java.util.ArrayList;

public class SearchAlgorithm {
    
    public static Product linearSearch(ArrayList<Product> products, String productId) {
        if (products == null || productId == null) {
            return null;
        }
        
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(productId)) {
                return products.get(i);
            }
        }
        
        return null;
    }
    
    public static int linearSearchIndex(ArrayList<Product> products, String productId) {
        if (products == null || productId == null) {
            return -1;
        }
        
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(productId)) {
                return i;
            }
        }
        
        return -1;
    }
}