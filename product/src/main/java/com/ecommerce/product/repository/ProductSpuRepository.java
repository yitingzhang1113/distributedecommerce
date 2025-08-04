package com.ecommerce.product.repository;

import com.ecommerce.product.models.ProductSpu;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductSpuRepository extends JpaRepository<ProductSpu, Long> {
    
    // 基础查询
    Optional<ProductSpu> findBySpuCode(String spuCode);
    
    List<ProductSpu> findByCategory(String category);
    
    List<ProductSpu> findByBrand(String brand);
    
    List<ProductSpu> findByStatus(String status);
    
    List<ProductSpu> findByFeaturedTrue();
    
    // 分页查询
    Page<ProductSpu> findByStatus(String status, Pageable pageable);
    
    Page<ProductSpu> findByCategory(String category, Pageable pageable);
    
    Page<ProductSpu> findByBrand(String brand, Pageable pageable);
    
    Page<ProductSpu> findByFeaturedTrue(Pageable pageable);
    
    // 价格范围查询
    @Query("SELECT p FROM ProductSpu p WHERE p.basePrice BETWEEN :minPrice AND :maxPrice")
    Page<ProductSpu> findByPriceRange(@Param("minPrice") BigDecimal minPrice, 
                                     @Param("maxPrice") BigDecimal maxPrice, 
                                     Pageable pageable);
    
    // 搜索查询
    @Query("SELECT p FROM ProductSpu p WHERE " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<ProductSpu> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
    
    // 复合查询
    @Query("SELECT p FROM ProductSpu p WHERE " +
           "(:category IS NULL OR p.category = :category) AND " +
           "(:brand IS NULL OR p.brand = :brand) AND " +
           "(:minPrice IS NULL OR p.basePrice >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.basePrice <= :maxPrice) AND " +
           "(:featured IS NULL OR p.featured = :featured) AND " +
           "p.status = 'ACTIVE'")
    Page<ProductSpu> findByFilters(@Param("category") String category,
                                  @Param("brand") String brand,
                                  @Param("minPrice") BigDecimal minPrice,
                                  @Param("maxPrice") BigDecimal maxPrice,
                                  @Param("featured") Boolean featured,
                                  Pageable pageable);
    
    // 排序查询
    @Query("SELECT p FROM ProductSpu p WHERE p.status = 'ACTIVE' ORDER BY p.viewCount DESC")
    Page<ProductSpu> findTopViewed(Pageable pageable);
    
    @Query("SELECT p FROM ProductSpu p WHERE p.status = 'ACTIVE' ORDER BY p.rating DESC")
    Page<ProductSpu> findTopRated(Pageable pageable);
    
    @Query("SELECT p FROM ProductSpu p WHERE p.status = 'ACTIVE' ORDER BY p.favoriteCount DESC")
    Page<ProductSpu> findTopFavorited(Pageable pageable);
    
    @Query("SELECT p FROM ProductSpu p WHERE p.status = 'ACTIVE' ORDER BY p.createdAt DESC")
    Page<ProductSpu> findLatest(Pageable pageable);
    
    // 统计查询
    @Query("SELECT COUNT(p) FROM ProductSpu p WHERE p.status = 'ACTIVE'")
    Long countActiveProducts();
    
    @Query("SELECT COUNT(p) FROM ProductSpu p WHERE p.category = :category AND p.status = 'ACTIVE'")
    Long countByCategory(@Param("category") String category);
    
    @Query("SELECT COUNT(p) FROM ProductSpu p WHERE p.brand = :brand AND p.status = 'ACTIVE'")
    Long countByBrand(@Param("brand") String brand);
    
    // 分类统计
    @Query("SELECT p.category, COUNT(p) FROM ProductSpu p WHERE p.status = 'ACTIVE' GROUP BY p.category")
    List<Object[]> countByCategoryGroup();
    
    @Query("SELECT p.brand, COUNT(p) FROM ProductSpu p WHERE p.status = 'ACTIVE' GROUP BY p.brand")
    List<Object[]> countByBrandGroup();
    
    // 价格统计
    @Query("SELECT MIN(p.basePrice), MAX(p.basePrice), AVG(p.basePrice) FROM ProductSpu p WHERE p.status = 'ACTIVE'")
    Object[] getPriceStatistics();
    
    @Query("SELECT MIN(p.basePrice), MAX(p.basePrice), AVG(p.basePrice) FROM ProductSpu p WHERE p.category = :category AND p.status = 'ACTIVE'")
    Object[] getPriceStatisticsByCategory(@Param("category") String category);
    
    // 检查是否存在
    boolean existsBySpuCode(String spuCode);
    
    boolean existsByName(String name);
    
    // 批量操作
    @Query("SELECT p FROM ProductSpu p WHERE p.id IN :ids")
    List<ProductSpu> findByIds(@Param("ids") List<Long> ids);
    
    // 更新统计信息
    @Query("UPDATE ProductSpu p SET p.viewCount = p.viewCount + 1 WHERE p.id = :id")
    void incrementViewCount(@Param("id") Long id);
    
    @Query("UPDATE ProductSpu p SET p.favoriteCount = p.favoriteCount + 1 WHERE p.id = :id")
    void incrementFavoriteCount(@Param("id") Long id);
    
    @Query("UPDATE ProductSpu p SET p.favoriteCount = p.favoriteCount - 1 WHERE p.id = :id AND p.favoriteCount > 0")
    void decrementFavoriteCount(@Param("id") Long id);
} 