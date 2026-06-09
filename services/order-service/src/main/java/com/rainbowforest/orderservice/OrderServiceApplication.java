package com.rainbowforest.orderservice;

import java.util.HashMap;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(OrderServiceApplication.class);
        
        Map<String, Object> config = new HashMap<>();
        config.put("server.port", "8083");
        config.put("spring.application.name", "order-service");
        
        // Cấu hình kết nối cơ sở dữ liệu MySQL của bạn
        config.put("spring.datasource.url", "jdbc:mysql://localhost:3306/orders?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC");
        config.put("spring.datasource.username", "root");
        config.put("spring.datasource.password", "");
        config.put("spring.jpa.hibernate.ddl-auto", "update");
        
        // Kết nối tổng đài danh bạ Eureka Server
        config.put("eureka.client.service-url.defaultZone", "http://localhost:8761/eureka/");

        // ======================================================================
        // 🔥 ĐÂY CHÍNH LÀ NƠI BẠN DÁN 3 DÒNG CẤU HÌNH KAFKA CHUẨN XỊN VÀO:
        // ======================================================================
        config.put("spring.kafka.bootstrap-servers", "localhost:9092");
        config.put("spring.kafka.producer.key-serializer", "org.apache.kafka.common.serialization.StringSerializer");
        config.put("spring.kafka.producer.value-serializer", "org.apache.kafka.common.serialization.StringSerializer");
        // ======================================================================

        app.setDefaultProperties(config);
        app.run(args);
    }
}