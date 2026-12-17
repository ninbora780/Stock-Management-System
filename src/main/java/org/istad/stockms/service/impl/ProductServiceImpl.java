package org.istad.stockms.service.impl;
import lombok.RequiredArgsConstructor;
import org.istad.stockms.model.Product;
import org.istad.stockms.repository.ProductRepository;
import org.istad.stockms.service.ProductService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    @Override
    public List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity) {
        return productRepository.findAvailableProduct(isAvailable, quantity);
    }
}