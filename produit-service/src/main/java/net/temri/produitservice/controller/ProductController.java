package net.temri.produitservice.controller;

import net.temri.produitservice.dto.ProductDto;
import net.temri.produitservice.entities.Product;
import net.temri.produitservice.mapper.ProductMapper;
import net.temri.produitservice.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produits")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    // Injection par constructeur
    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    
    @GetMapping("/available")
    @PreAuthorize("hasRole('USER')")
    public List<Product> getAvailableProducts() {
        return productService.getAvailableProducts();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    //TODO ajouter les autres endpoints (POST, PUT, DELETE) si nécessaire
    //TODO : ajouter produit
    // POST ProduitDto

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto) {
        // 1. Transformer le DTO reçu en entité
        Product entity = productMapper.toEntity(productDto);

        // 2. Sauvegarder l’entité en base
        Product saved = productService.saveProduct(entity);

        // 3. Transformer l’entité sauvegardée en DTO de réponse
        ProductDto responseDto = productMapper.toDto(saved);

        // 4. Retourner le DTO avec un code 201 Created
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseDto);
    }

}
