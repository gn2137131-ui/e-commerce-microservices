package com.rainbowforest.recommendationservice; // Hoặc com.rainbowforest tùy thuộc package hiện tại của bạn

import java.util.HashMap;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients; // <-- THÊM DÒNG IMPORT NÀY

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients // <-- THÊM ANNOTATION NÀY ĐỂ BẬT FEIGN CLIENT
public class ProductRecommendationApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ProductRecommendationApplication.class);
        
        Map<String, Object> config = new HashMap<>();
        config.put("server.port", "8084");
        config.put("spring.application.name", "product-recommendation-service");
        
        config.put("spring.datasource.url", "jdbc:mysql://localhost:3306/product_recommendations?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC");
        config.put("spring.datasource.username", "root");
        config.put("spring.datasource.password", ""); 
        config.put("spring.datasource.driver-class-name", "com.mysql.cj.jdbc.Driver");
        
        config.put("spring.jpa.hibernate.ddl-auto", "update");
        config.put("spring.jpa.show-sql", "true");
        config.put("spring.jpa.database-platform", "org.hibernate.dialect.MySQL8Dialect");
        
        config.put("eureka.client.service-url.defaultZone", "http://localhost:8761/eureka/");

        app.setDefaultProperties(config);
        app.run(args);
    }
}