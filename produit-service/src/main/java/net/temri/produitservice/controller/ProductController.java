package net.temri.produitservice.controller;

import net.temri.produitservice.entities.Product;
import net.temri.produitservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produits")
public class ProductController {

    @Autowired
    private ProductRepository produitRepository;

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public List<Product> getAll() {
        return produitRepository.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public Product getById(@PathVariable Long id) {
        return produitRepository.findById(id).orElse(null);
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public Product create(@RequestBody Product produit) {
        return produitRepository.save(produit);
    }
}
