package service;

import model.Product;
import exception.OutOfStockException;

import java.util.*;

public class InventoryService {
    private Map<Integer, Product> productMap = new HashMap<>();

    // Add product
    public void addProduct(Product p) {
        productMap.put(p.getId(), p);
    }

    // Get product
    public Product getProduct(int id) {
        return productMap.get(id);
    }

    // Sell product
    public double sellProduct(int id, int qty) throws OutOfStockException {
        Product p = productMap.get(id);

        if (p == null) {
            throw new OutOfStockException("Product not found!");
        }

        if (p.getQuantity() < qty) {
            throw new OutOfStockException("Insufficient stock!");
        }

        p.setQuantity(p.getQuantity() - qty);
        return qty * p.getPrice();
    }

    public Collection<Product> getAllProducts() {
        return productMap.values();
    }
}