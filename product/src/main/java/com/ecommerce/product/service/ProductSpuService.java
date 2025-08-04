package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductSpuDto;
import com.ecommerce.product.models.ProductSpu;
import com.ecommerce.product.repository.ProductSpuRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductSpuService {
    
    private final ProductSpuRepository productSpuRepository;
    
    // 基础CRUD操作
    public ProductSpuDto createProductSpu(ProductSpuDto.CreateProductSpuDto createDto) {
        log.info("Creating new product SPU: {}", createDto.getSpuCode());
        
        // 检查SPU代码是否已存在
        if (productSpuRepository.existsBySpuCode(createDto.getSpuCode())) {
            throw new IllegalArgumentException("SPU code already exists: " + createDto.getSpuCode());
        }
        
        ProductSpu spu = new ProductSpu();
        spu.setSpuCode(createDto.getSpuCode());
        spu.setName(createDto.getName());
        spu.setDescription(createDto.getDescription());
        spu.setCategory(createDto.getCategory());
        spu.setBrand(createDto.getBrand());
        spu.setBasePrice(createDto.getBasePrice());
        spu.setSalePrice(createDto.getSalePrice());
        spu.setMainImage(createDto.getMainImage());
        spu.setImages(createDto.getImages());
        spu.setAttributes(createDto.getAttributes());
        spu.setSpecifications(createDto.getSpecifications());
        spu.setFeatures(createDto.getFeatures());
        spu.setWarranty(createDto.getWarranty());
        spu.setSeoTitle(createDto.getSeoTitle());
        spu.setSeoDescription(createDto.getSeoDescription());
        spu.setSeoKeywords(createDto.getSeoKeywords());
        spu.setFeatured(createDto.getFeatured());
        spu.setSortOrder(createDto.getSortOrder());
        
        ProductSpu savedSpu = productSpuRepository.save(spu);
        return convertToDto(savedSpu);
    }
    
    public ProductSpuDto updateProductSpu(Long id, ProductSpuDto.UpdateProductSpuDto updateDto) {
        log.info("Updating product SPU: {}", id);
        
        ProductSpu spu = productSpuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product SPU not found: " + id));
        
        if (updateDto.getName() != null) spu.setName(updateDto.getName());
        if (updateDto.getDescription() != null) spu.setDescription(updateDto.getDescription());
        if (updateDto.getCategory() != null) spu.setCategory(updateDto.getCategory());
        if (updateDto.getBrand() != null) spu.setBrand(updateDto.getBrand());
        if (updateDto.getBasePrice() != null) spu.setBasePrice(updateDto.getBasePrice());
        if (updateDto.getSalePrice() != null) spu.setSalePrice(updateDto.getSalePrice());
        if (updateDto.getMainImage() != null) spu.setMainImage(updateDto.getMainImage());
        if (updateDto.getImages() != null) spu.setImages(updateDto.getImages());
        if (updateDto.getAttributes() != null) spu.setAttributes(updateDto.getAttributes());
        if (updateDto.getSpecifications() != null) spu.setSpecifications(updateDto.getSpecifications());
        if (updateDto.getFeatures() != null) spu.setFeatures(updateDto.getFeatures());
        if (updateDto.getWarranty() != null) spu.setWarranty(updateDto.getWarranty());
        if (updateDto.getSeoTitle() != null) spu.setSeoTitle(updateDto.getSeoTitle());
        if (updateDto.getSeoDescription() != null) spu.setSeoDescription(updateDto.getSeoDescription());
        if (updateDto.getSeoKeywords() != null) spu.setSeoKeywords(updateDto.getSeoKeywords());
        if (updateDto.getStatus() != null) spu.setStatus(updateDto.getStatus());
        if (updateDto.getFeatured() != null) spu.setFeatured(updateDto.getFeatured());
        if (updateDto.getSortOrder() != null) spu.setSortOrder(updateDto.getSortOrder());
        
        ProductSpu updatedSpu = productSpuRepository.save(spu);
        return convertToDto(updatedSpu);
    }
    
    public ProductSpuDto getProductSpuById(Long id) {
        log.info("Getting product SPU by ID: {}", id);
        
        ProductSpu spu = productSpuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product SPU not found: " + id));
        
        // 增加浏览次数
        spu.incrementViewCount();
        productSpuRepository.save(spu);
        
        return convertToDto(spu);
    }
    
    public ProductSpuDto getProductSpuByCode(String spuCode) {
        log.info("Getting product SPU by code: {}", spuCode);
        
        ProductSpu spu = productSpuRepository.findBySpuCode(spuCode)
                .orElseThrow(() -> new IllegalArgumentException("Product SPU not found: " + spuCode));
        
        // 增加浏览次数
        spu.incrementViewCount();
        productSpuRepository.save(spu);
        
        return convertToDto(spu);
    }
    
    public void deleteProductSpu(Long id) {
        log.info("Deleting product SPU: {}", id);
        
        ProductSpu spu = productSpuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product SPU not found: " + id));
        
        spu.setStatus("DELETED");
        productSpuRepository.save(spu);
    }
    
    // 分页查询
    public Page<ProductSpuDto> getAllProductSpus(Pageable pageable) {
        log.info("Getting all product SPUs with pagination");
        
        Page<ProductSpu> spus = productSpuRepository.findByStatus("ACTIVE", pageable);
        return spus.map(this::convertToDto);
    }
    
    public Page<ProductSpuDto> getProductSpusByCategory(String category, Pageable pageable) {
        log.info("Getting product SPUs by category: {}", category);
        
        Page<ProductSpu> spus = productSpuRepository.findByCategory(category, pageable);
        return spus.map(this::convertToDto);
    }
    
    public Page<ProductSpuDto> getProductSpusByBrand(String brand, Pageable pageable) {
        log.info("Getting product SPUs by brand: {}", brand);
        
        Page<ProductSpu> spus = productSpuRepository.findByBrand(brand, pageable);
        return spus.map(this::convertToDto);
    }
    
    public Page<ProductSpuDto> getFeaturedProductSpus(Pageable pageable) {
        log.info("Getting featured product SPUs");
        
        Page<ProductSpu> spus = productSpuRepository.findByFeaturedTrue(pageable);
        return spus.map(this::convertToDto);
    }
    
    // 搜索功能
    public Page<ProductSpuDto> searchProductSpus(String keyword, Pageable pageable) {
        log.info("Searching product SPUs with keyword: {}", keyword);
        
        Page<ProductSpu> spus = productSpuRepository.searchByKeyword(keyword, pageable);
        return spus.map(this::convertToDto);
    }
    
    public Page<ProductSpuDto> searchProductSpus(ProductSpuDto.ProductSearchDto searchDto) {
        log.info("Searching product SPUs with filters");
        
        // 构建分页和排序
        Sort sort = buildSort(searchDto.getSortBy(), searchDto.getSortOrder());
        Pageable pageable = PageRequest.of(
            searchDto.getPage() != null ? searchDto.getPage() : 0,
            searchDto.getSize() != null ? searchDto.getSize() : 20,
            sort
        );
        
        // 构建过滤条件
        Page<ProductSpu> spus = productSpuRepository.findByFilters(
            searchDto.getCategory(),
            searchDto.getBrand(),
            searchDto.getMinPrice(),
            searchDto.getMaxPrice(),
            searchDto.getFeatured(),
            pageable
        );
        
        return spus.map(this::convertToDto);
    }
    
    // 排序查询
    public Page<ProductSpuDto> getTopViewedProductSpus(Pageable pageable) {
        log.info("Getting top viewed product SPUs");
        
        Page<ProductSpu> spus = productSpuRepository.findTopViewed(pageable);
        return spus.map(this::convertToDto);
    }
    
    public Page<ProductSpuDto> getTopRatedProductSpus(Pageable pageable) {
        log.info("Getting top rated product SPUs");
        
        Page<ProductSpu> spus = productSpuRepository.findTopRated(pageable);
        return spus.map(this::convertToDto);
    }
    
    public Page<ProductSpuDto> getLatestProductSpus(Pageable pageable) {
        log.info("Getting latest product SPUs");
        
        Page<ProductSpu> spus = productSpuRepository.findLatest(pageable);
        return spus.map(this::convertToDto);
    }
    
    // 统计功能
    public Long getActiveProductCount() {
        return productSpuRepository.countActiveProducts();
    }
    
    public Long getProductCountByCategory(String category) {
        return productSpuRepository.countByCategory(category);
    }
    
    public Long getProductCountByBrand(String brand) {
        return productSpuRepository.countByBrand(brand);
    }
    
    // 辅助方法
    private Sort buildSort(String sortBy, String sortOrder) {
        if (sortBy == null) {
            sortBy = "createdAt";
        }
        if (sortOrder == null) {
            sortOrder = "desc";
        }
        
        Sort.Direction direction = "asc".equalsIgnoreCase(sortOrder) ? 
            Sort.Direction.ASC : Sort.Direction.DESC;
        
        return Sort.by(direction, sortBy);
    }
    
    private ProductSpuDto convertToDto(ProductSpu spu) {
        ProductSpuDto dto = new ProductSpuDto();
        dto.setId(spu.getId());
        dto.setSpuCode(spu.getSpuCode());
        dto.setName(spu.getName());
        dto.setDescription(spu.getDescription());
        dto.setCategory(spu.getCategory());
        dto.setBrand(spu.getBrand());
        dto.setBasePrice(spu.getBasePrice());
        dto.setSalePrice(spu.getSalePrice());
        dto.setCurrentPrice(spu.getCurrentPrice());
        dto.setMainImage(spu.getMainImage());
        dto.setImages(spu.getImages());
        dto.setAttributes(spu.getAttributes());
        dto.setStatus(spu.getStatus());
        dto.setFeatured(spu.getFeatured());
        dto.setSortOrder(spu.getSortOrder());
        dto.setSpecifications(spu.getSpecifications());
        dto.setFeatures(spu.getFeatures());
        dto.setWarranty(spu.getWarranty());
        dto.setSeoTitle(spu.getSeoTitle());
        dto.setSeoDescription(spu.getSeoDescription());
        dto.setSeoKeywords(spu.getSeoKeywords());
        dto.setViewCount(spu.getViewCount());
        dto.setFavoriteCount(spu.getFavoriteCount());
        dto.setRating(spu.getRating());
        dto.setReviewCount(spu.getReviewCount());
        dto.setOnSale(spu.isOnSale());
        dto.setHasStock(spu.hasStock());
        dto.setTotalStock(spu.getTotalStock());
        dto.setCreatedAt(spu.getCreatedAt());
        dto.setUpdatedAt(spu.getUpdatedAt());
        
        // 转换SKUs（如果需要）
        if (spu.getSkus() != null) {
            dto.setSkus(spu.getSkus().stream()
                .map(this::convertSkuToDto)
                .collect(Collectors.toList()));
        }
        
        return dto;
    }
    
    private ProductSkuDto convertSkuToDto(com.ecommerce.product.models.ProductSku sku) {
        ProductSkuDto dto = new ProductSkuDto();
        dto.setId(sku.getId());
        dto.setSkuCode(sku.getSkuCode());
        dto.setSpuId(sku.getSpu().getId());
        dto.setName(sku.getName());
        dto.setDescription(sku.getDescription());
        dto.setPrice(sku.getPrice());
        dto.setSalePrice(sku.getSalePrice());
        dto.setCurrentPrice(sku.getCurrentPrice());
        dto.setStockQuantity(sku.getStockQuantity());
        dto.setReservedQuantity(sku.getReservedQuantity());
        dto.setAvailableQuantity(sku.getAvailableQuantity());
        dto.setMainImage(sku.getMainImage());
        dto.setImages(sku.getImages());
        dto.setAttributes(sku.getAttributes());
        dto.setStatus(sku.getStatus());
        dto.setFeatured(sku.getFeatured());
        dto.setSortOrder(sku.getSortOrder());
        dto.setWeight(sku.getWeight());
        dto.setLength(sku.getLength());
        dto.setWidth(sku.getWidth());
        dto.setHeight(sku.getHeight());
        dto.setBarcode(sku.getBarcode());
        dto.setManufacturerCode(sku.getManufacturerCode());
        dto.setMinOrderQuantity(sku.getMinOrderQuantity());
        dto.setMaxOrderQuantity(sku.getMaxOrderQuantity());
        dto.setAllowBackorder(sku.getAllowBackorder());
        dto.setReorderPoint(sku.getReorderPoint());
        dto.setReorderQuantity(sku.getReorderQuantity());
        dto.setRating(sku.getRating());
        dto.setReviewCount(sku.getReviewCount());
        dto.setViewCount(sku.getViewCount());
        dto.setFavoriteCount(sku.getFavoriteCount());
        dto.setOnSale(sku.isOnSale());
        dto.setInStock(sku.isInStock());
        dto.setLowStock(sku.isLowStock());
        dto.setAttributeDisplay(sku.getAttributeDisplay());
        dto.setCreatedAt(sku.getCreatedAt());
        dto.setUpdatedAt(sku.getUpdatedAt());
        
        return dto;
    }
} 