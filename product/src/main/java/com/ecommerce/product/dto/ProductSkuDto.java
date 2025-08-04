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
public class ProductSkuDto {
    
    private Long id;
    private String skuCode;
    private Long spuId;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal salePrice;
    private BigDecimal currentPrice;
    private Integer stockQuantity;
    private Integer reservedQuantity;
    private Integer availableQuantity;
    private String mainImage;
    private List<String> images;
    private Map<String, String> attributes;
    private String status;
    private Boolean featured;
    private Integer sortOrder;
    private BigDecimal weight;
    private BigDecimal length;
    private BigDecimal width;
    private BigDecimal height;
    private String barcode;
    private String manufacturerCode;
    private Integer minOrderQuantity;
    private Integer maxOrderQuantity;
    private Boolean allowBackorder;
    private Integer reorderPoint;
    private Integer reorderQuantity;
    private Double rating;
    private Integer reviewCount;
    private Integer viewCount;
    private Integer favoriteCount;
    private Boolean onSale;
    private Boolean inStock;
    private Boolean lowStock;
    private String attributeDisplay;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // 简化的DTO，用于列表展示
    public static class ProductSkuSummaryDto {
        private Long id;
        private String skuCode;
        private String name;
        private BigDecimal currentPrice;
        private String mainImage;
        private String status;
        private Boolean inStock;
        private Boolean onSale;
        private String attributeDisplay;
    }
    
    // 用于创建的DTO
    public static class CreateProductSkuDto {
        private String skuCode;
        private Long spuId;
        private String name;
        private String description;
        private BigDecimal price;
        private BigDecimal salePrice;
        private Integer stockQuantity;
        private String mainImage;
        private List<String> images;
        private Map<String, String> attributes;
        private BigDecimal weight;
        private BigDecimal length;
        private BigDecimal width;
        private BigDecimal height;
        private String barcode;
        private String manufacturerCode;
        private Integer minOrderQuantity;
        private Integer maxOrderQuantity;
        private Boolean allowBackorder;
        private Integer reorderPoint;
        private Integer reorderQuantity;
        private Boolean featured;
        private Integer sortOrder;
    }
    
    // 用于更新的DTO
    public static class UpdateProductSkuDto {
        private String name;
        private String description;
        private BigDecimal price;
        private BigDecimal salePrice;
        private Integer stockQuantity;
        private String mainImage;
        private List<String> images;
        private Map<String, String> attributes;
        private BigDecimal weight;
        private BigDecimal length;
        private BigDecimal width;
        private BigDecimal height;
        private String barcode;
        private String manufacturerCode;
        private Integer minOrderQuantity;
        private Integer maxOrderQuantity;
        private Boolean allowBackorder;
        private Integer reorderPoint;
        private Integer reorderQuantity;
        private String status;
        private Boolean featured;
        private Integer sortOrder;
    }
    
    // 用于库存管理的DTO
    public static class StockUpdateDto {
        private Long skuId;
        private Integer quantity;
        private String operation; // ADD, CONSUME, RESERVE, RELEASE
        private String reason;
    }
    
    // 用于批量操作的DTO
    public static class BatchStockUpdateDto {
        private List<StockUpdateDto> updates;
    }
    
    // 用于搜索的DTO
    public static class SkuSearchDto {
        private Long spuId;
        private String keyword;
        private String status;
        private BigDecimal minPrice;
        private BigDecimal maxPrice;
        private Boolean inStock;
        private Boolean onSale;
        private Map<String, String> attributes;
        private String sortBy; // price, stockQuantity, createdAt, rating
        private String sortOrder; // asc, desc
        private Integer page;
        private Integer size;
    }
    
    // 用于过滤的DTO
    public static class SkuFilterDto {
        private Long spuId;
        private List<String> statuses;
        private BigDecimal minPrice;
        private BigDecimal maxPrice;
        private Boolean inStock;
        private Boolean onSale;
        private Map<String, List<String>> attributes;
    }
} 