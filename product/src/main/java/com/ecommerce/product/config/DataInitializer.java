package com.ecommerce.product.config;

import com.ecommerce.product.models.Product;
import com.ecommerce.product.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据，避免重复插入
        if (productRepository.count() == 0) {
            initializeProducts();
        }
    }

    private void initializeProducts() {
        Product product1 = new Product();
        product1.setName("iPhone 16 Pro");
        product1.setDescription("Latest iPhone with amazing features and advanced camera system");
        product1.setPrice(new BigDecimal("1099.99"));
        product1.setStockQuantity(50);
        product1.setCategory("Electronics");
        product1.setImageUrl("https://placehold.co/600x400");
        product1.setActive(true);

        Product product2 = new Product();
        product2.setName("MacBook Pro 14");
        product2.setDescription("Powerful laptop for professionals with M3 chip");
        product2.setPrice(new BigDecimal("1999.99"));
        product2.setStockQuantity(30);
        product2.setCategory("Electronics");
        product2.setImageUrl("https://placehold.co/600x400");
        product2.setActive(true);

        Product product3 = new Product();
        product3.setName("Nike Air Max 270");
        product3.setDescription("Comfortable running shoes with excellent cushioning");
        product3.setPrice(new BigDecimal("129.99"));
        product3.setStockQuantity(100);
        product3.setCategory("Sports");
        product3.setImageUrl("https://placehold.co/600x400");
        product3.setActive(true);

        Product product4 = new Product();
        product4.setName("Samsung 4K Smart TV");
        product4.setDescription("55-inch 4K Ultra HD Smart TV with HDR");
        product4.setPrice(new BigDecimal("799.99"));
        product4.setStockQuantity(25);
        product4.setCategory("Electronics");
        product4.setImageUrl("https://placehold.co/600x400");
        product4.setActive(true);

        Product product5 = new Product();
        product5.setName("Coffee Maker");
        product5.setDescription("Programmable coffee maker with thermal carafe");
        product5.setPrice(new BigDecimal("89.99"));
        product5.setStockQuantity(75);
        product5.setCategory("Home & Kitchen");
        product5.setImageUrl("https://placehold.co/600x400");
        product5.setActive(true);

        productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5));
        
        System.out.println("✅ 示例商品数据已初始化完成！");
    }
} 