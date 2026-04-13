package org.example.session07.controller;

import org.example.session07.model.dto.ProductCreateDTO;
import org.example.session07.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public String showProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "productList";
    }

    @GetMapping("/add")
    public String addProduct(Model model) {
        model.addAttribute("product", new ProductCreateDTO());
        return "product-form";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute ProductCreateDTO productCreateDTO) throws IOException {
        productService.addProduct(productCreateDTO);
        return "redirect:/products";
    }
}
