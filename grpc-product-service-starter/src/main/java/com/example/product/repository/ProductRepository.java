package com.example.product.repository;

import com.example.product.Product;

import java.util.*;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */

public class ProductRepository {

    private final Map<Integer, Product> products = new HashMap<>();
    // TODO: Store products in an appropriate collection.

    public ProductRepository(){
        addItem(1,"a","a",2.1,true,"Electronics",1f);
        addItem(2,"b","b",2.2,true,"Books",2f);
        addItem(3,"c","c",2.3,true,"Home",3f);
        addItem(4,"d","d",2.4,false,"Accessories",4f);
        addItem(5,"e","e",2.5,true,"Accessories",5f);
        addItem(6,"f","f",2.6,false,"Home",6f);
        addItem(7,"g","g",2.7,true,"Home",7f);
    }
    private void addItem(int id, String name, String description, double price, boolean available, String category,float value ) {
        Product a =Product.newBuilder()
                .setProductId(id)
                .setName(name)
                .setDescription(description)
                .setPrice(price)
                .setAvailable(available)
                .setCategory(category)
                .setRating(value)
                .build();
        products.put(id, a);
    }

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        products.get(productId);
        return Optional.ofNullable(products.get(productId));
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return new ArrayList<>(products.values());
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.

        return products.values().stream().filter(Product::getAvailable).toList();
    }
}
