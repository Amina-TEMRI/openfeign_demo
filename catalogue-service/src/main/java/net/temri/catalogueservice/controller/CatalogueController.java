package net.temri.catalogueservice.controller;

import net.temri.catalogueservice.dto.ProductDto;
import net.temri.catalogueservice.feign.ProductClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalogue")
public class CatalogueController {
    private final ProductClient produitClient;

    public CatalogueController(ProductClient produitClient) {
        this.produitClient = produitClient;
    }

    @GetMapping("/produits")
    public List<ProductDto> getProduits() {
        return produitClient.findAll();
    }

    @GetMapping("/produits/{id}")
    public ProductDto getProduit(@PathVariable Long id) {
        return produitClient.findById(id);
    }
}
