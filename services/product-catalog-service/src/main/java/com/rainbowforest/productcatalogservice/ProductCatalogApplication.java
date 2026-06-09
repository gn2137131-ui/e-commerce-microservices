package com.rainbowforest.productcatalogservice;

import java.util.HashMap;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ProductCatalogApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ProductCatalogApplication.class);
        
        Map<String, Object> config = new HashMap<>();
        config.put("server.port", "8082"); // Cổng độc lập cho Catalog Service
        config.put("spring.application.name", "product-catalog-service"); // Khớp với cấu hình định tuyến của Gateway
        
        // Cấu hình kết nối MySQL. 
        // LƯU Ý: Nếu trên phpMyAdmin các bảng sản phẩm nằm chung database 'users' thì giữ nguyên. 
        // Còn nếu nằm ở database khác (VD: 'products') thì bạn đổi chữ /users thành /products nhé!
        config.put("spring.datasource.url", "jdbc:mysql://localhost:3306/product_catalog?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC");
        config.put("spring.datasource.username", "root");
        config.put("spring.datasource.password", ""); 
        config.put("spring.datasource.driver-class-name", "com.mysql.cj.jdbc.Driver");
        
        // Cấu hình Hibernate
        config.put("spring.jpa.hibernate.ddl-auto", "update");
        config.put("spring.jpa.show-sql", "true");
        config.put("spring.jpa.database-platform", "org.hibernate.dialect.MySQL8Dialect");
        
        // Kết nối Tổng đài Eureka
        config.put("eureka.client.service-url.defaultZone", "http://localhost:8761/eureka/");


        // Dán thêm các dòng này vào Map config của ProductRecommendationServiceApplication.java
        config.put("spring.kafka.bootstrap-servers", "localhost:9092");
        config.put("spring.kafka.consumer.group-id", "recommendation-group");
        config.put("spring.kafka.consumer.key-deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
        config.put("spring.kafka.consumer.value-deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
        config.put("spring.kafka.consumer.auto-offset-reset", "earliest");

        app.setDefaultProperties(config);
        app.run(args);
    }
}