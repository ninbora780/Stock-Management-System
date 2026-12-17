package org.istad.stockms.controller;
import lombok.RequiredArgsConstructor;
import org.istad.stockms.model.Product;
import org.istad.stockms.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;
    @GetMapping("/available")
    public List<Product> findAvailableProducts(@RequestParam Boolean isAvailable, @RequestParam Integer quantity) {
        return productService.findAvailableProducts(isAvailable, quantity);
    }
}