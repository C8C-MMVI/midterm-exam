package com.rav.midterm.services;

import com.rav.midterm.dto.ProductDTO;
import com.rav.midterm.models.Product;
import com.rav.midterm.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(int id) {
        return repository.findById(id).orElse(null);
    }

    public Product save(ProductDTO product) {
        Product newProduct = new Product();
        newProduct.setName(product.getName());
        newProduct.setDescription(product.getDescription());
        newProduct.setStock(product.getStock());
        newProduct.setUnit(product.getUnit());
        newProduct.setPrice(product.getPrice());
        return repository.save(newProduct);
    }

    public Product updateProduct(Product product, ProductDTO productDTO) {
        product.setName(product.getName());
        product.setDescription(product.getDescription());
        product.setStock(product.getStock());
        product.setUnit(product.getUnit());
        product.setPrice(product.getPrice());
        return repository.save(product);
    }


    public void deleteProduct(int id) {
        repository.deleteById(id);
    }
}
