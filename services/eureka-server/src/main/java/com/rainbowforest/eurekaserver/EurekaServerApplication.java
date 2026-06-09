package com.rainbowforest.eurekaserver;

import java.util.Collections;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(EurekaServerApplication.class);
        
        // Ép buộc ứng dụng luôn luôn chạy trên cổng 8761 độc lập với file cấu hình
        app.setDefaultProperties(Collections.singletonMap("server.port", "8761"));
        
        app.run(args);
    }
}