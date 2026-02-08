package com.inventory.service;

import com.inventory.entity.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class ProductService {

    public List<Product> listAll() {
        return Product.listAll();
    }

    public Product findById(Long id) {
        return Product.findById(id);
    }

    @Transactional
    public Product create(Product product) {
        product.persist();
        return product;
    }

    @Transactional
    public Product update(Long id, Product updated) {
        Product p = Product.findById(id);
        if (p == null) return null;

        p.code = updated.code;
        p.name = updated.name;
        p.price = updated.price;

        return p;
    }

    @Transactional
    public boolean delete(Long id) {
        return Product.deleteById(id);
    }
}
