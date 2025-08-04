package com.ecommerce.user.config;

import com.ecommerce.user.models.Address;
import com.ecommerce.user.models.User;
import com.ecommerce.user.models.UserRole;
import com.ecommerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据，避免重复插入
        if (userRepository.count() == 0) {
            initializeUsers();
        }
    }

    private void initializeUsers() {
        // 创建示例地址
        Address address1 = new Address();
        address1.setStreet("123 Main Street");
        address1.setCity("New York");
        address1.setState("NY");
        address1.setZipcode("10001");
        address1.setCountry("USA");

        Address address2 = new Address();
        address2.setStreet("456 Oak Avenue");
        address2.setCity("Los Angeles");
        address2.setState("CA");
        address2.setZipcode("90210");
        address2.setCountry("USA");

        Address address3 = new Address();
        address3.setStreet("789 Pine Road");
        address3.setCity("Chicago");
        address3.setState("IL");
        address3.setZipcode("60601");
        address3.setCountry("USA");

        // 创建示例用户
        User user1 = new User();
        user1.setKeycloakId("user-001");
        user1.setFirstName("John");
        user1.setLastName("Doe");
        user1.setEmail("john.doe@example.com");
        user1.setPhone("+1-555-0101");
        user1.setRole(UserRole.CUSTOMER);
        user1.setAddress(address1);

        User user2 = new User();
        user2.setKeycloakId("user-002");
        user2.setFirstName("Jane");
        user2.setLastName("Smith");
        user2.setEmail("jane.smith@example.com");
        user2.setPhone("+1-555-0102");
        user2.setRole(UserRole.CUSTOMER);
        user2.setAddress(address2);

        User user3 = new User();
        user3.setKeycloakId("user-003");
        user3.setFirstName("Admin");
        user3.setLastName("User");
        user3.setEmail("admin@example.com");
        user3.setPhone("+1-555-0103");
        user3.setRole(UserRole.ADMIN);
        user3.setAddress(address3);

        userRepository.saveAll(Arrays.asList(user1, user2, user3));
        
        System.out.println("✅ 示例用户数据已初始化完成！");
    }
} 