package net.temri.produitservice.service;

import net.temri.produitservice.entities.Product;
import net.temri.produitservice.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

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

    // Récupérer un produit par ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Créer ou mettre à jour un produit
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Supprimer un produit par ID
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Vérifier si un produit est disponible (stock > 0)
    public boolean isProductAvailable(Long id) {
        Optional<Product> productOpt = productRepository.findById(id);
        return productOpt.map(product -> product.getStockQty() > 0).orElse(false);
    }

    // Récupérer uniquement les produits disponibles
    public List<Product> getAvailableProducts() {
        return productRepository.findAll().stream()
                .filter(product -> product.getStockQty() > 0)
                .toList();
    }
}
