package net.temri.produitservice.mapper;

import net.temri.produitservice.dto.ProductDto;
import net.temri.produitservice.entities.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(ProductDto dto);
    ProductDto toDto(Product entity);
}
