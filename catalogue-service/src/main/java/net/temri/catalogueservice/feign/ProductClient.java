package net.temri.catalogueservice.feign;

import net.temri.catalogueservice.dto.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

//@FeignClient(name = "produit-service", url = "${produit.service.url}")
@FeignClient(name = "produit-service", url = "http://localhost:8081",configuration = FeignConfig.class)
public interface ProductClient {
    @GetMapping("/produits")
    List<Product> findAll();

    @GetMapping("/produits/{id}")
    Product findById(@PathVariable("id") Long id);
}
