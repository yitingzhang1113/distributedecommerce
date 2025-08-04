package com.ecommerce.product.repository;

import com.ecommerce.product.models.ProductSku;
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
public interface ProductSkuRepository extends JpaRepository<ProductSku, Long> {
    
    // 基础查询
    Optional<ProductSku> findBySkuCode(String skuCode);
    
    List<ProductSku> findBySpuId(Long spuId);
    
    List<ProductSku> findByStatus(String status);
    
    List<ProductSku> findBySpuIdAndStatus(Long spuId, String status);
    
    // 库存查询
    List<ProductSku> findByStockQuantityGreaterThan(Integer quantity);
    
    List<ProductSku> findByAvailableQuantityGreaterThan(Integer quantity);
    
    List<ProductSku> findByStockQuantityLessThanEqual(Integer quantity);
    
    @Query("SELECT s FROM ProductSku s WHERE s.stockQuantity <= s.reorderPoint")
    List<ProductSku> findLowStockItems();
    
    @Query("SELECT s FROM ProductSku s WHERE s.stockQuantity = 0")
    List<ProductSku> findOutOfStockItems();
    
    // 价格查询
    @Query("SELECT s FROM ProductSku s WHERE s.price BETWEEN :minPrice AND :maxPrice")
    Page<ProductSku> findByPriceRange(@Param("minPrice") BigDecimal minPrice, 
                                     @Param("maxPrice") BigDecimal maxPrice, 
                                     Pageable pageable);
    
    @Query("SELECT s FROM ProductSku s WHERE s.salePrice IS NOT NULL AND s.salePrice < s.price")
    List<ProductSku> findOnSaleItems();
    
    // 属性查询
    @Query("SELECT s FROM ProductSku s JOIN s.attributes a WHERE a.key = :attributeName AND a.value = :attributeValue")
    List<ProductSku> findByAttribute(@Param("attributeName") String attributeName, 
                                   @Param("attributeValue") String attributeValue);
    
    @Query("SELECT s FROM ProductSku s JOIN s.attributes a WHERE a.key = :attributeName AND a.value IN :attributeValues")
    List<ProductSku> findByAttributeValues(@Param("attributeName") String attributeName, 
                                         @Param("attributeValues") List<String> attributeValues);
    
    // 复合查询
    @Query("SELECT s FROM ProductSku s WHERE " +
           "(:spuId IS NULL OR s.spu.id = :spuId) AND " +
           "(:status IS NULL OR s.status = :status) AND " +
           "(:minPrice IS NULL OR s.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR s.price <= :maxPrice) AND " +
           "(:inStock IS NULL OR s.availableQuantity > 0)")
    Page<ProductSku> findByFilters(@Param("spuId") Long spuId,
                                  @Param("status") String status,
                                  @Param("minPrice") BigDecimal minPrice,
                                  @Param("maxPrice") BigDecimal maxPrice,
                                  @Param("inStock") Boolean inStock,
                                  Pageable pageable);
    
    // 排序查询
    @Query("SELECT s FROM ProductSku s WHERE s.status = 'ACTIVE' ORDER BY s.viewCount DESC")
    Page<ProductSku> findTopViewed(Pageable pageable);
    
    @Query("SELECT s FROM ProductSku s WHERE s.status = 'ACTIVE' ORDER BY s.rating DESC")
    Page<ProductSku> findTopRated(Pageable pageable);
    
    @Query("SELECT s FROM ProductSku s WHERE s.status = 'ACTIVE' ORDER BY s.favoriteCount DESC")
    Page<ProductSku> findTopFavorited(Pageable pageable);
    
    @Query("SELECT s FROM ProductSku s WHERE s.status = 'ACTIVE' ORDER BY s.createdAt DESC")
    Page<ProductSku> findLatest(Pageable pageable);
    
    // 统计查询
    @Query("SELECT COUNT(s) FROM ProductSku s WHERE s.status = 'ACTIVE'")
    Long countActiveSkus();
    
    @Query("SELECT COUNT(s) FROM ProductSku s WHERE s.spu.id = :spuId AND s.status = 'ACTIVE'")
    Long countBySpuId(@Param("spuId") Long spuId);
    
    @Query("SELECT COUNT(s) FROM ProductSku s WHERE s.stockQuantity > 0")
    Long countInStock();
    
    @Query("SELECT COUNT(s) FROM ProductSku s WHERE s.stockQuantity = 0")
    Long countOutOfStock();
    
    @Query("SELECT COUNT(s) FROM ProductSku s WHERE s.stockQuantity <= s.reorderPoint")
    Long countLowStock();
    
    // 库存统计
    @Query("SELECT SUM(s.stockQuantity) FROM ProductSku s WHERE s.status = 'ACTIVE'")
    Long getTotalStock();
    
    @Query("SELECT SUM(s.stockQuantity) FROM ProductSku s WHERE s.spu.id = :spuId AND s.status = 'ACTIVE'")
    Long getTotalStockBySpuId(@Param("spuId") Long spuId);
    
    @Query("SELECT SUM(s.availableQuantity) FROM ProductSku s WHERE s.status = 'ACTIVE'")
    Long getTotalAvailableStock();
    
    // 价格统计
    @Query("SELECT MIN(s.price), MAX(s.price), AVG(s.price) FROM ProductSku s WHERE s.status = 'ACTIVE'")
    Object[] getPriceStatistics();
    
    @Query("SELECT MIN(s.price), MAX(s.price), AVG(s.price) FROM ProductSku s WHERE s.spu.id = :spuId AND s.status = 'ACTIVE'")
    Object[] getPriceStatisticsBySpuId(@Param("spuId") Long spuId);
    
    // 检查是否存在
    boolean existsBySkuCode(String skuCode);
    
    boolean existsByBarcode(String barcode);
    
    boolean existsByManufacturerCode(String manufacturerCode);
    
    // 批量操作
    @Query("SELECT s FROM ProductSku s WHERE s.id IN :ids")
    List<ProductSku> findByIds(@Param("ids") List<Long> ids);
    
    @Query("SELECT s FROM ProductSku s WHERE s.skuCode IN :skuCodes")
    List<ProductSku> findBySkuCodes(@Param("skuCodes") List<String> skuCodes);
    
    // 更新库存
    @Query("UPDATE ProductSku s SET s.stockQuantity = s.stockQuantity - :quantity, " +
           "s.availableQuantity = GREATEST(0, s.stockQuantity - s.reservedQuantity) " +
           "WHERE s.id = :id AND s.stockQuantity >= :quantity")
    int consumeStock(@Param("id") Long id, @Param("quantity") Integer quantity);
    
    @Query("UPDATE ProductSku s SET s.stockQuantity = s.stockQuantity + :quantity, " +
           "s.availableQuantity = GREATEST(0, s.stockQuantity - s.reservedQuantity) " +
           "WHERE s.id = :id")
    int addStock(@Param("id") Long id, @Param("quantity") Integer quantity);
    
    @Query("UPDATE ProductSku s SET s.reservedQuantity = s.reservedQuantity + :quantity, " +
           "s.availableQuantity = GREATEST(0, s.stockQuantity - s.reservedQuantity) " +
           "WHERE s.id = :id AND s.availableQuantity >= :quantity")
    int reserveStock(@Param("id") Long id, @Param("quantity") Integer quantity);
    
    @Query("UPDATE ProductSku s SET s.reservedQuantity = s.reservedQuantity - :quantity, " +
           "s.availableQuantity = GREATEST(0, s.stockQuantity - s.reservedQuantity) " +
           "WHERE s.id = :id AND s.reservedQuantity >= :quantity")
    int releaseReservedStock(@Param("id") Long id, @Param("quantity") Integer quantity);
    
    // 更新统计信息
    @Query("UPDATE ProductSku s SET s.viewCount = s.viewCount + 1 WHERE s.id = :id")
    void incrementViewCount(@Param("id") Long id);
    
    @Query("UPDATE ProductSku s SET s.favoriteCount = s.favoriteCount + 1 WHERE s.id = :id")
    void incrementFavoriteCount(@Param("id") Long id);
    
    @Query("UPDATE ProductSku s SET s.favoriteCount = s.favoriteCount - 1 WHERE s.id = :id AND s.favoriteCount > 0")
    void decrementFavoriteCount(@Param("id") Long id);
    
    // 更新状态
    @Query("UPDATE ProductSku s SET s.status = CASE " +
           "WHEN s.stockQuantity <= 0 THEN 'OUT_OF_STOCK' " +
           "WHEN s.stockQuantity <= s.reorderPoint THEN 'LOW_STOCK' " +
           "ELSE 'ACTIVE' END " +
           "WHERE s.id = :id")
    void updateStatus(@Param("id") Long id);
} 