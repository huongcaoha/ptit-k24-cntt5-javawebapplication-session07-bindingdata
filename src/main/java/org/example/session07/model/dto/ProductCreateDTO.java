package org.example.session07.model.dto;

import org.springframework.web.multipart.MultipartFile;

public class ProductCreateDTO {
    private String name;
    private double price;
    private int quantity;
    private MultipartFile imageUrl ;

    public ProductCreateDTO() {
    }

    public ProductCreateDTO(String name, double price, int quantity, MultipartFile imageUrl) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public MultipartFile getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(MultipartFile imageUrl) {
        this.imageUrl = imageUrl;
    }
}
