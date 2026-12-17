package org.istad.stockms.service;
import org.istad.stockms.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity);
}