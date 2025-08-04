package com.ecommerce.product.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "product_spus")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSpu {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String spuCode;
    
    @Column(nullable = false)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false)
    private String category;
    
    @Column(nullable = false)
    private String brand;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal basePrice;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal salePrice;
    
    @Column(nullable = false)
    private String mainImage;
    
    @ElementCollection
    @CollectionTable(name = "product_spu_images", joinColumns = @JoinColumn(name = "spu_id"))
    @Column(name = "image_url")
    private List<String> images;
    
    @ElementCollection
    @CollectionTable(name = "product_spu_attributes", joinColumns = @JoinColumn(name = "spu_id"))
    @MapKeyColumn(name = "attribute_name")
    @Column(name = "attribute_value")
    private java.util.Map<String, String> attributes;
    
    @Column(nullable = false)
    private String status = "ACTIVE"; // ACTIVE, INACTIVE, DELETED
    
    @Column(nullable = false)
    private Boolean featured = false;
    
    @Column(nullable = false)
    private Integer sortOrder = 0;
    
    @Column(columnDefinition = "TEXT")
    private String specifications;
    
    @Column(columnDefinition = "TEXT")
    private String features;
    
    @Column(columnDefinition = "TEXT")
    private String warranty;
    
    @Column(nullable = false)
    private String seoTitle;
    
    @Column(columnDefinition = "TEXT")
    private String seoDescription;
    
    @Column(nullable = false)
    private String seoKeywords;
    
    @Column(nullable = false)
    private Integer viewCount = 0;
    
    @Column(nullable = false)
    private Integer favoriteCount = 0;
    
    @Column(nullable = false)
    private Double rating = 0.0;
    
    @Column(nullable = false)
    private Integer reviewCount = 0;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "spu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductSku> skus;
    
    // 业务方法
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
    
    public boolean isOnSale() {
        return salePrice != null && salePrice.compareTo(basePrice) < 0;
    }
    
    public BigDecimal getCurrentPrice() {
        return isOnSale() ? salePrice : basePrice;
    }
    
    public boolean hasStock() {
        return skus != null && skus.stream().anyMatch(sku -> sku.getStockQuantity() > 0);
    }
    
    public Integer getTotalStock() {
        return skus != null ? skus.stream().mapToInt(ProductSku::getStockQuantity).sum() : 0;
    }
} 