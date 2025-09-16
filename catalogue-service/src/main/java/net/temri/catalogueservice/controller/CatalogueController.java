package net.temri.catalogueservice.controller;

import net.temri.catalogueservice.dto.ProductDto;
import net.temri.catalogueservice.service.CatalogueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalogue/produits")
public class CatalogueController {

    private final CatalogueService catalogueService;

    public CatalogueController(CatalogueService catalogueService) {
        this.catalogueService = catalogueService;
    }

    @GetMapping
    public List<ProductDto> getProduits() {
        return catalogueService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDto getProduit(@PathVariable Long id) {
        return catalogueService.getProductById(id);
    }

    //TODO : ajouter endpoint pour ajouter produit

    @PostMapping(consumes = "application/json", produces = "application/json")
    public ProductDto addProduit(@RequestBody ProductDto dto) {
        return catalogueService.addProduct(dto);
    }

}
