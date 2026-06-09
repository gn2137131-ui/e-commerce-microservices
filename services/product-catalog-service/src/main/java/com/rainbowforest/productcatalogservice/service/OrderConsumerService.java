package com.rainbowforest.productcatalogservice.service; // Nhớ check đúng package của bạn nhé

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumerService {

    // Lắng nghe chính xác tên Topic mà Order Service bắn ra lúc nãy
    @KafkaListener(topics = "order-events-topic", groupId = "recommendation-group")
    public void consumeOrderEvent(String message) {
        System.out.println("\n========================================================");
        System.out.println("🔥 KAFKA CONSUMER: DA NHAN DUOC TIN NHAN DON HANG MOI!");
        System.out.println("--> DU LIEU THO (JSON): " + message);
        System.out.println("========================================================\n");
        
        // Tại đây bạn có thể dùng ObjectMapper để giải mã ngược ra đối tượng và xử lý logic tùy ý
    }
}