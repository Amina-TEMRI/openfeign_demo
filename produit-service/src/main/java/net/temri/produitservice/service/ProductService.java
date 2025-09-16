package net.temri.produitservice.service;

import net.temri.produitservice.entities.Product;
import net.temri.produitservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ProductService {
    private final ProductRepository productRepository;

    // Injection par constructeur (meilleure pratique)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Récupérer tous les produits
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Récupérer uniquement les produits disponibles
    public List<Product> getAvailableProducts() {
        // recuperer tous les produits avec une quantité en stock > 0
        // filtrer sur les produits ayant une quantité en stock > 0
        return productRepository.findAll()
                .stream()
                .filter(product -> product.getStockQty() > 0)
                .toList();

    }
    // Récupérer un produit par ID
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

}

