package com.ecommerce.product.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "product_skus")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSku {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String skuCode;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spu_id", nullable = false)
    private ProductSpu spu;
    
    @Column(nullable = false)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal price;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal salePrice;
    
    @Column(nullable = false)
    private Integer stockQuantity = 0;
    
    @Column(nullable = false)
    private Integer reservedQuantity = 0;
    
    @Column(nullable = false)
    private Integer availableQuantity = 0;
    
    @Column(nullable = false)
    private String mainImage;
    
    @ElementCollection
    @CollectionTable(name = "product_sku_images", joinColumns = @JoinColumn(name = "sku_id"))
    @Column(name = "image_url")
    private java.util.List<String> images;
    
    @ElementCollection
    @CollectionTable(name = "product_sku_attributes", joinColumns = @JoinColumn(name = "sku_id"))
    @MapKeyColumn(name = "attribute_name")
    @Column(name = "attribute_value")
    private Map<String, String> attributes;
    
    @Column(nullable = false)
    private String status = "ACTIVE"; // ACTIVE, INACTIVE, OUT_OF_STOCK
    
    @Column(nullable = false)
    private Boolean featured = false;
    
    @Column(nullable = false)
    private Integer sortOrder = 0;
    
    @Column(precision = 10, scale = 3)
    private BigDecimal weight;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal length;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal width;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal height;
    
    @Column(nullable = false)
    private String barcode;
    
    @Column(nullable = false)
    private String manufacturerCode;
    
    @Column(nullable = false)
    private Integer minOrderQuantity = 1;
    
    @Column(nullable = false)
    private Integer maxOrderQuantity = 999;
    
    @Column(nullable = false)
    private Boolean allowBackorder = false;
    
    @Column(nullable = false)
    private Integer reorderPoint = 10;
    
    @Column(nullable = false)
    private Integer reorderQuantity = 50;
    
    @Column(nullable = false)
    private Double rating = 0.0;
    
    @Column(nullable = false)
    private Integer reviewCount = 0;
    
    @Column(nullable = false)
    private Integer viewCount = 0;
    
    @Column(nullable = false)
    private Integer favoriteCount = 0;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    // 业务方法
    public void updateStock(Integer quantity) {
        this.stockQuantity = quantity;
        this.availableQuantity = Math.max(0, this.stockQuantity - this.reservedQuantity);
        updateStatus();
    }
    
    public void reserveStock(Integer quantity) {
        if (this.availableQuantity >= quantity) {
            this.reservedQuantity += quantity;
            this.availableQuantity = Math.max(0, this.stockQuantity - this.reservedQuantity);
        } else {
            throw new IllegalStateException("Insufficient available stock");
        }
    }
    
    public void releaseReservedStock(Integer quantity) {
        if (this.reservedQuantity >= quantity) {
            this.reservedQuantity -= quantity;
            this.availableQuantity = Math.max(0, this.stockQuantity - this.reservedQuantity);
        }
    }
    
    public void consumeStock(Integer quantity) {
        if (this.stockQuantity >= quantity) {
            this.stockQuantity -= quantity;
            this.availableQuantity = Math.max(0, this.stockQuantity - this.reservedQuantity);
            updateStatus();
        } else {
            throw new IllegalStateException("Insufficient stock");
        }
    }
    
    private void updateStatus() {
        if (this.stockQuantity <= 0) {
            this.status = "OUT_OF_STOCK";
        } else if (this.stockQuantity <= this.reorderPoint) {
            this.status = "LOW_STOCK";
        } else {
            this.status = "ACTIVE";
        }
    }
    
    public boolean isOnSale() {
        return salePrice != null && salePrice.compareTo(price) < 0;
    }
    
    public BigDecimal getCurrentPrice() {
        return isOnSale() ? salePrice : price;
    }
    
    public boolean isInStock() {
        return this.availableQuantity > 0;
    }
    
    public boolean isLowStock() {
        return this.stockQuantity <= this.reorderPoint;
    }
    
    public void incrementViewCount() {
        this.viewCount++;
    }
    
    public void incrementFavoriteCount() {
        this.favoriteCount++;
    }
    
    public void decrementFavoriteCount() {
        if (this.favoriteCount > 0) {
            this.favoriteCount--;
        }
    }
    
    public void updateRating(Double newRating, Integer newReviewCount) {
        this.rating = newRating;
        this.reviewCount = newReviewCount;
    }
    
    public String getAttributeValue(String attributeName) {
        return attributes != null ? attributes.get(attributeName) : null;
    }
    
    public void setAttributeValue(String attributeName, String value) {
        if (attributes == null) {
            attributes = new java.util.HashMap<>();
        }
        attributes.put(attributeName, value);
    }
    
    public String getAttributeDisplay() {
        if (attributes == null || attributes.isEmpty()) {
            return "";
        }
        return attributes.entrySet().stream()
                .map(entry -> entry.getKey() + ": " + entry.getValue())
                .reduce((a, b) -> a + ", " + b)
                .orElse("");
    }
} 