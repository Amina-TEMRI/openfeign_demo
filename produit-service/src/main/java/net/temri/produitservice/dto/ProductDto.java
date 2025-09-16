package net.temri.produitservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    private String name;
    private String description;
    private double price;
    private String currency;
    private int stockQty;
}
