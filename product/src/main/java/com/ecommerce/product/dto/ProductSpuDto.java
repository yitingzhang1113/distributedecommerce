package com.ecommerce.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSpuDto {
    
    private Long id;
    private String spuCode;
    private String name;
    private String description;
    private String category;
    private String brand;
    private BigDecimal basePrice;
    private BigDecimal salePrice;
    private BigDecimal currentPrice;
    private String mainImage;
    private List<String> images;
    private Map<String, String> attributes;
    private String status;
    private Boolean featured;
    private Integer sortOrder;
    private String specifications;
    private String features;
    private String warranty;
    private String seoTitle;
    private String seoDescription;
    private String seoKeywords;
    private Integer viewCount;
    private Integer favoriteCount;
    private Double rating;
    private Integer reviewCount;
    private Boolean onSale;
    private Boolean hasStock;
    private Integer totalStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<ProductSkuDto> skus;
    
    // 简化的DTO，用于列表展示
    public static class ProductSpuSummaryDto {
        private Long id;
        private String spuCode;
        private String name;
        private String category;
        private String brand;
        private BigDecimal currentPrice;
        private String mainImage;
        private String status;
        private Boolean featured;
        private Double rating;
        private Integer reviewCount;
        private Boolean onSale;
        private Boolean hasStock;
        private LocalDateTime createdAt;
    }
    
    // 用于创建的DTO
    public static class CreateProductSpuDto {
        private String spuCode;
        private String name;
        private String description;
        private String category;
        private String brand;
        private BigDecimal basePrice;
        private BigDecimal salePrice;
        private String mainImage;
        private List<String> images;
        private Map<String, String> attributes;
        private String specifications;
        private String features;
        private String warranty;
        private String seoTitle;
        private String seoDescription;
        private String seoKeywords;
        private Boolean featured;
        private Integer sortOrder;
    }
    
    // 用于更新的DTO
    public static class UpdateProductSpuDto {
        private String name;
        private String description;
        private String category;
        private String brand;
        private BigDecimal basePrice;
        private BigDecimal salePrice;
        private String mainImage;
        private List<String> images;
        private Map<String, String> attributes;
        private String specifications;
        private String features;
        private String warranty;
        private String seoTitle;
        private String seoDescription;
        private String seoKeywords;
        private String status;
        private Boolean featured;
        private Integer sortOrder;
    }
    
    // 用于搜索的DTO
    public static class ProductSearchDto {
        private String keyword;
        private String category;
        private String brand;
        private BigDecimal minPrice;
        private BigDecimal maxPrice;
        private Boolean featured;
        private Boolean onSale;
        private Boolean inStock;
        private String sortBy; // name, price, rating, createdAt, viewCount
        private String sortOrder; // asc, desc
        private Integer page;
        private Integer size;
    }
    
    // 用于过滤的DTO
    public static class ProductFilterDto {
        private List<String> categories;
        private List<String> brands;
        private BigDecimal minPrice;
        private BigDecimal maxPrice;
        private Boolean featured;
        private Boolean onSale;
        private Boolean inStock;
        private Map<String, List<String>> attributes;
    }
} 