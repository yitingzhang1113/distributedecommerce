package com.ecommerce.product.config;

import com.ecommerce.product.models.ProductSpu;
import com.ecommerce.product.models.ProductSku;
import com.ecommerce.product.repository.ProductSpuRepository;
import com.ecommerce.product.repository.ProductSkuRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class SpuSkuDataInitializer implements CommandLineRunner {
    
    private final ProductSpuRepository productSpuRepository;
    private final ProductSkuRepository productSkuRepository;
    
    @Override
    public void run(String... args) throws Exception {
        if (productSpuRepository.count() == 0) {
            initializeSpuSkuData();
        }
    }
    
    private void initializeSpuSkuData() {
        log.info("🚀 开始初始化SPU/SKU示例数据...");
        
        // 创建iPhone 15 SPU
        ProductSpu iphoneSpu = createIphoneSpu();
        ProductSpu savedIphoneSpu = productSpuRepository.save(iphoneSpu);
        
        // 创建iPhone 15的SKUs
        createIphoneSkus(savedIphoneSpu);
        
        // 创建MacBook Pro SPU
        ProductSpu macbookSpu = createMacbookSpu();
        ProductSpu savedMacbookSpu = productSpuRepository.save(macbookSpu);
        
        // 创建MacBook Pro的SKUs
        createMacbookSkus(savedMacbookSpu);
        
        // 创建Nike Air Max SPU
        ProductSpu nikeSpu = createNikeSpu();
        ProductSpu savedNikeSpu = productSpuRepository.save(nikeSpu);
        
        // 创建Nike Air Max的SKUs
        createNikeSkus(savedNikeSpu);
        
        log.info("✅ SPU/SKU示例数据初始化完成！");
    }
    
    private ProductSpu createIphoneSpu() {
        ProductSpu spu = new ProductSpu();
        spu.setSpuCode("IPHONE15");
        spu.setName("iPhone 15");
        spu.setDescription("最新款iPhone，搭载A17 Pro芯片，配备48MP主摄像头，支持USB-C接口");
        spu.setCategory("Electronics");
        spu.setBrand("Apple");
        spu.setBasePrice(new BigDecimal("799.00"));
        spu.setSalePrice(new BigDecimal("749.00"));
        spu.setMainImage("https://placehold.co/600x400/000000/FFFFFF?text=iPhone+15");
        spu.setImages(Arrays.asList(
            "https://placehold.co/600x400/000000/FFFFFF?text=iPhone+15+1",
            "https://placehold.co/600x400/000000/FFFFFF?text=iPhone+15+2",
            "https://placehold.co/600x400/000000/FFFFFF?text=iPhone+15+3"
        ));
        
        Map<String, String> attributes = new HashMap<>();
        attributes.put("处理器", "A17 Pro");
        attributes.put("屏幕尺寸", "6.1英寸");
        attributes.put("存储", "128GB/256GB/512GB");
        attributes.put("颜色", "黑色/白色/蓝色/粉色");
        spu.setAttributes(attributes);
        
        spu.setSpecifications("6.1英寸Super Retina XDR显示屏，A17 Pro芯片，48MP主摄像头，USB-C接口");
        spu.setFeatures("Face ID，无线充电，防水防尘，5G网络");
        spu.setWarranty("1年有限保修");
        spu.setSeoTitle("iPhone 15 - 最新款苹果手机");
        spu.setSeoDescription("购买最新款iPhone 15，搭载A17 Pro芯片，48MP摄像头，支持USB-C");
        spu.setSeoKeywords("iPhone 15,苹果手机,智能手机,A17 Pro,48MP摄像头");
        spu.setFeatured(true);
        spu.setSortOrder(1);
        
        return spu;
    }
    
    private void createIphoneSkus(ProductSpu spu) {
        // iPhone 15 128GB 黑色
        ProductSku sku1 = new ProductSku();
        sku1.setSkuCode("IPHONE15-128-BLACK");
        sku1.setSpu(spu);
        sku1.setName("iPhone 15 128GB 黑色");
        sku1.setDescription("iPhone 15 128GB存储 黑色版本");
        sku1.setPrice(new BigDecimal("799.00"));
        sku1.setSalePrice(new BigDecimal("749.00"));
        sku1.setStockQuantity(50);
        sku1.setAvailableQuantity(50);
        sku1.setMainImage("https://placehold.co/600x400/000000/FFFFFF?text=iPhone+15+Black");
        sku1.setBarcode("1234567890123");
        sku1.setManufacturerCode("IP15-128-BLK");
        
        Map<String, String> attributes1 = new HashMap<>();
        attributes1.put("存储", "128GB");
        attributes1.put("颜色", "黑色");
        sku1.setAttributes(attributes1);
        
        productSkuRepository.save(sku1);
        
        // iPhone 15 256GB 白色
        ProductSku sku2 = new ProductSku();
        sku2.setSkuCode("IPHONE15-256-WHITE");
        sku2.setSpu(spu);
        sku2.setName("iPhone 15 256GB 白色");
        sku2.setDescription("iPhone 15 256GB存储 白色版本");
        sku2.setPrice(new BigDecimal("899.00"));
        sku2.setSalePrice(new BigDecimal("849.00"));
        sku2.setStockQuantity(30);
        sku2.setAvailableQuantity(30);
        sku2.setMainImage("https://placehold.co/600x400/FFFFFF/000000?text=iPhone+15+White");
        sku2.setBarcode("1234567890124");
        sku2.setManufacturerCode("IP15-256-WHT");
        
        Map<String, String> attributes2 = new HashMap<>();
        attributes2.put("存储", "256GB");
        attributes2.put("颜色", "白色");
        sku2.setAttributes(attributes2);
        
        productSkuRepository.save(sku2);
        
        // iPhone 15 512GB 蓝色
        ProductSku sku3 = new ProductSku();
        sku3.setSkuCode("IPHONE15-512-BLUE");
        sku3.setSpu(spu);
        sku3.setName("iPhone 15 512GB 蓝色");
        sku3.setDescription("iPhone 15 512GB存储 蓝色版本");
        sku3.setPrice(new BigDecimal("1099.00"));
        sku3.setSalePrice(new BigDecimal("1049.00"));
        sku3.setStockQuantity(20);
        sku3.setAvailableQuantity(20);
        sku3.setMainImage("https://placehold.co/600x400/0066CC/FFFFFF?text=iPhone+15+Blue");
        sku3.setBarcode("1234567890125");
        sku3.setManufacturerCode("IP15-512-BLU");
        
        Map<String, String> attributes3 = new HashMap<>();
        attributes3.put("存储", "512GB");
        attributes3.put("颜色", "蓝色");
        sku3.setAttributes(attributes3);
        
        productSkuRepository.save(sku3);
    }
    
    private ProductSpu createMacbookSpu() {
        ProductSpu spu = new ProductSpu();
        spu.setSpuCode("MACBOOKPRO14");
        spu.setName("MacBook Pro 14");
        spu.setDescription("14英寸MacBook Pro，搭载M3 Pro芯片，专业级性能");
        spu.setCategory("Electronics");
        spu.setBrand("Apple");
        spu.setBasePrice(new BigDecimal("1999.00"));
        spu.setMainImage("https://placehold.co/600x400/000000/FFFFFF?text=MacBook+Pro+14");
        spu.setImages(Arrays.asList(
            "https://placehold.co/600x400/000000/FFFFFF?text=MacBook+Pro+14+1",
            "https://placehold.co/600x400/000000/FFFFFF?text=MacBook+Pro+14+2"
        ));
        
        Map<String, String> attributes = new HashMap<>();
        attributes.put("处理器", "M3 Pro");
        attributes.put("屏幕尺寸", "14英寸");
        attributes.put("存储", "512GB/1TB/2TB");
        attributes.put("内存", "8GB/16GB/32GB");
        spu.setAttributes(attributes);
        
        spu.setSpecifications("14英寸Liquid Retina XDR显示屏，M3 Pro芯片，Liquid Retina XDR显示屏");
        spu.setFeatures("Touch ID，背光妙控键盘，Force Touch触控板，Thunderbolt 4");
        spu.setWarranty("1年有限保修");
        spu.setSeoTitle("MacBook Pro 14 - 专业级笔记本电脑");
        spu.setSeoDescription("购买MacBook Pro 14，搭载M3 Pro芯片，专业级性能");
        spu.setSeoKeywords("MacBook Pro 14,苹果笔记本,M3 Pro,专业级");
        spu.setFeatured(true);
        spu.setSortOrder(2);
        
        return spu;
    }
    
    private void createMacbookSkus(ProductSpu spu) {
        // MacBook Pro 14 512GB 8GB
        ProductSku sku1 = new ProductSku();
        sku1.setSkuCode("MBP14-512-8GB");
        sku1.setSpu(spu);
        sku1.setName("MacBook Pro 14 512GB 8GB内存");
        sku1.setDescription("MacBook Pro 14 512GB存储 8GB内存版本");
        sku1.setPrice(new BigDecimal("1999.00"));
        sku1.setStockQuantity(25);
        sku1.setAvailableQuantity(25);
        sku1.setMainImage("https://placehold.co/600x400/000000/FFFFFF?text=MacBook+Pro+14+8GB");
        sku1.setBarcode("1234567890126");
        sku1.setManufacturerCode("MBP14-512-8");
        
        Map<String, String> attributes1 = new HashMap<>();
        attributes1.put("存储", "512GB");
        attributes1.put("内存", "8GB");
        sku1.setAttributes(attributes1);
        
        productSkuRepository.save(sku1);
        
        // MacBook Pro 14 1TB 16GB
        ProductSku sku2 = new ProductSku();
        sku2.setSkuCode("MBP14-1TB-16GB");
        sku2.setSpu(spu);
        sku2.setName("MacBook Pro 14 1TB 16GB内存");
        sku2.setDescription("MacBook Pro 14 1TB存储 16GB内存版本");
        sku2.setPrice(new BigDecimal("2499.00"));
        sku2.setStockQuantity(15);
        sku2.setAvailableQuantity(15);
        sku2.setMainImage("https://placehold.co/600x400/000000/FFFFFF?text=MacBook+Pro+14+16GB");
        sku2.setBarcode("1234567890127");
        sku2.setManufacturerCode("MBP14-1TB-16");
        
        Map<String, String> attributes2 = new HashMap<>();
        attributes2.put("存储", "1TB");
        attributes2.put("内存", "16GB");
        sku2.setAttributes(attributes2);
        
        productSkuRepository.save(sku2);
    }
    
    private ProductSpu createNikeSpu() {
        ProductSpu spu = new ProductSpu();
        spu.setSpuCode("NIKEAIRMAX270");
        spu.setName("Nike Air Max 270");
        spu.setDescription("Nike Air Max 270运动鞋，舒适缓震，时尚设计");
        spu.setCategory("Shoes");
        spu.setBrand("Nike");
        spu.setBasePrice(new BigDecimal("129.99"));
        spu.setSalePrice(new BigDecimal("99.99"));
        spu.setMainImage("https://placehold.co/600x400/FF6600/FFFFFF?text=Nike+Air+Max+270");
        spu.setImages(Arrays.asList(
            "https://placehold.co/600x400/FF6600/FFFFFF?text=Nike+Air+Max+270+1",
            "https://placehold.co/600x400/FF6600/FFFFFF?text=Nike+Air+Max+270+2"
        ));
        
        Map<String, String> attributes = new HashMap<>();
        attributes.put("鞋底", "Air Max 270气垫");
        attributes.put("材质", "网面+合成革");
        attributes.put("鞋码", "US 7-12");
        attributes.put("颜色", "黑色/白色/红色/蓝色");
        spu.setAttributes(attributes);
        
        spu.setSpecifications("Air Max 270气垫，网面鞋面，橡胶外底");
        spu.setFeatures("缓震技术，透气网面，舒适贴合");
        spu.setWarranty("90天质保");
        spu.setSeoTitle("Nike Air Max 270 - 舒适运动鞋");
        spu.setSeoDescription("购买Nike Air Max 270运动鞋，舒适缓震，时尚设计");
        spu.setSeoKeywords("Nike Air Max 270,运动鞋,缓震,舒适");
        spu.setFeatured(false);
        spu.setSortOrder(3);
        
        return spu;
    }
    
    private void createNikeSkus(ProductSpu spu) {
        // Nike Air Max 270 黑色 US 9
        ProductSku sku1 = new ProductSku();
        sku1.setSkuCode("NIKE270-BLACK-US9");
        sku1.setSpu(spu);
        sku1.setName("Nike Air Max 270 黑色 US 9");
        sku1.setDescription("Nike Air Max 270 黑色 US 9码");
        sku1.setPrice(new BigDecimal("129.99"));
        sku1.setSalePrice(new BigDecimal("99.99"));
        sku1.setStockQuantity(100);
        sku1.setAvailableQuantity(100);
        sku1.setMainImage("https://placehold.co/600x400/000000/FFFFFF?text=Nike+270+Black+US9");
        sku1.setBarcode("1234567890128");
        sku1.setManufacturerCode("NIKE270-BLK-9");
        
        Map<String, String> attributes1 = new HashMap<>();
        attributes1.put("颜色", "黑色");
        attributes1.put("鞋码", "US 9");
        sku1.setAttributes(attributes1);
        
        productSkuRepository.save(sku1);
        
        // Nike Air Max 270 白色 US 10
        ProductSku sku2 = new ProductSku();
        sku2.setSkuCode("NIKE270-WHITE-US10");
        sku2.setSpu(spu);
        sku2.setName("Nike Air Max 270 白色 US 10");
        sku2.setDescription("Nike Air Max 270 白色 US 10码");
        sku2.setPrice(new BigDecimal("129.99"));
        sku2.setSalePrice(new BigDecimal("99.99"));
        sku2.setStockQuantity(80);
        sku2.setAvailableQuantity(80);
        sku2.setMainImage("https://placehold.co/600x400/FFFFFF/000000?text=Nike+270+White+US10");
        sku2.setBarcode("1234567890129");
        sku2.setManufacturerCode("NIKE270-WHT-10");
        
        Map<String, String> attributes2 = new HashMap<>();
        attributes2.put("颜色", "白色");
        attributes2.put("鞋码", "US 10");
        sku2.setAttributes(attributes2);
        
        productSkuRepository.save(sku2);
    }
} 