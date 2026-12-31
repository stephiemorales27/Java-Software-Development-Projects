package com.example.ecommerce;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // TODO 14: guardar nuevo producto
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // TODO 14: buscar producto por id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // TODO 14: actualizar producto por id
    public Product updateProduct(Long id, Product updatedProduct) {
        Optional<Product> existingProduct = productRepository.findById(id);
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setName(updatedProduct.getName());
            product.setPrice(updatedProduct.getPrice());
            product.setDescription(updatedProduct.getDescription());
            return productRepository.save(product);
        }
        return null;
    }

    // TODO 14: eliminar producto por id
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}

