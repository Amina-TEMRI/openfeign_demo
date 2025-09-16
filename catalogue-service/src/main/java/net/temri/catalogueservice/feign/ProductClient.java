package net.temri.catalogueservice.feign;

import net.temri.catalogueservice.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

//@FeignClient(name = "produit-service", url = "${produit.service.url}")
@FeignClient(name = "produit-service", url = "${produit.service.url}", configuration = RestTemplateConfig.class)
public interface ProductClient {
    @GetMapping("/produits")
    List<ProductDto> findAll();

    @GetMapping("/produits/{id}")
    ProductDto findById(@PathVariable("id") Long id);

    //TODO : appller l'endpoint de ajout produit

    @PostMapping(value = "/produits", consumes = "application/json")
    ProductDto addProduct(@RequestBody ProductDto productDto);
}
