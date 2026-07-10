package com.shopez.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal discount;
    private Integer stock;
    private Integer sold;
    private String sku;
    private Long categoryId;
    private String categoryName;
    private Long sellerId;
    private String sellerName;
    private Float rating;
    private Integer reviewCount;
    private Boolean active;
    private List<ProductImageDTO> images;
}
