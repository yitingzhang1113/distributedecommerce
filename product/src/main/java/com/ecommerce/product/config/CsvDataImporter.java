package com.ecommerce.product.config;

import com.ecommerce.product.models.Product;
import com.ecommerce.product.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CsvDataImporter implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据，避免重复导入
        if (productRepository.count() == 0) {
            importProductsFromCsv();
        }
    }

    private void importProductsFromCsv() {
        try {
            ClassPathResource resource = new ClassPathResource("data/products.csv");
            if (!resource.exists()) {
                log.info("CSV文件不存在，跳过数据导入");
                return;
            }

            List<Product> products = new ArrayList<>();
            
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(resource.getInputStream()))) {
                
                String line;
                boolean isFirstLine = true;
                
                while ((line = reader.readLine()) != null) {
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue; // 跳过标题行
                    }
                    
                    Product product = parseProductFromCsv(line);
                    if (product != null) {
                        products.add(product);
                    }
                }
            }
            
            if (!products.isEmpty()) {
                productRepository.saveAll(products);
                log.info("✅ 成功从CSV导入 {} 个商品", products.size());
            }
            
        } catch (IOException e) {
            log.error("导入CSV数据时发生错误: {}", e.getMessage());
        }
    }

    private Product parseProductFromCsv(String line) {
        try {
            // 使用逗号分隔，但处理引号内的逗号
            String[] fields = parseCsvLine(line);
            
            if (fields.length < 5) {
                log.warn("CSV行数据不完整，跳过: {}", line);
                return null;
            }
            
            Product product = new Product();
            product.setName(fields[0].trim());
            product.setDescription(fields[1].trim());
            product.setPrice(new BigDecimal(fields[2].trim()));
            product.setStockQuantity(Integer.parseInt(fields[3].trim()));
            product.setCategory(fields[4].trim());
            
            // 图片URL是可选的
            if (fields.length > 5 && !fields[5].trim().isEmpty()) {
                product.setImageUrl(fields[5].trim());
            } else {
                product.setImageUrl("https://placehold.co/600x400");
            }
            
            product.setActive(true);
            
            return product;
            
        } catch (Exception e) {
            log.error("解析CSV行时发生错误: {} - {}", line, e.getMessage());
            return null;
        }
    }

    private String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(currentField.toString());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        
        fields.add(currentField.toString());
        return fields.toArray(new String[0]);
    }
} 