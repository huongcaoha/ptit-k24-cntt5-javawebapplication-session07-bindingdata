package org.example.session07.repository;

import org.example.session07.model.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {
    private List<Product> productList;
    private int currentId = 1 ;

    public ProductRepository() {
        productList = new ArrayList<>();
    }

    public void addProduct(Product product) {
        product.setId(currentId++);
        productList.add(product);
    }

    public List<Product> getProductList() {
        return productList;
    }
}
