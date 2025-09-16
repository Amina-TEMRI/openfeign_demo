package net.temri.catalogueservice.service;

import net.temri.catalogueservice.dto.ProductDto;
import net.temri.catalogueservice.feign.ProductClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogueService {

    private final ProductClient productClient;

    public CatalogueService(ProductClient productClient) {
        this.productClient = productClient;
    }

    public ProductDto addProduct(ProductDto dto) {
        var response = productClient.addProduct(dto);
        return response;
    }

    public List<ProductDto> getAllProducts() {
        return productClient.findAll();
    }

    public ProductDto getProductById(Long id) {
        return productClient.findById(id);
    }
}
