package com.codomax.ecommerce.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.codomax.ecommerce.entity.Product;
import com.codomax.ecommerce.exception.ResourceNotFoundException;
import com.codomax.ecommerce.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }

    public List<Product> getAll() { return repository.findAll(); }
    public Product getById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }
    public Product create(Product product) { product.setId(null); return repository.save(product); }
    public Product update(Long id, Product input) {
        Product product = getById(id);
        product.setName(input.getName());
        product.setDescription(input.getDescription());
        product.setPrice(input.getPrice());
        product.setStockQuantity(input.getStockQuantity());
        return repository.save(product);
    }
    public void delete(Long id) { repository.delete(getById(id)); }
}
