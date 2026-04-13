package org.example.session07.service;

import org.example.session07.model.dto.ProductCreateDTO;
import org.example.session07.model.entity.Product;
import org.example.session07.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.getProductList();
    }

    public boolean addProduct(ProductCreateDTO productCreateDTO) throws IOException {
        if (productCreateDTO.getImageUrl().isEmpty() || productCreateDTO.getImageUrl() == null ) {
            return false;
        }
        String uploadDir = "D:/PTIT/Java_Web_Application/Session07/src/main/resources/uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()){
            dir.mkdirs();
        }
        String filePath =  uploadDir + productCreateDTO.getImageUrl().getOriginalFilename();
        productCreateDTO.getImageUrl().transferTo(new File(filePath));
        Product product = new Product();
        product.setName(productCreateDTO.getName());
        product.setPrice(productCreateDTO.getPrice());
        product.setQuantity(productCreateDTO.getQuantity());
        product.setImageUrl(productCreateDTO.getImageUrl().getOriginalFilename());
        productRepository.addProduct(product);
        return true;
    }
}
