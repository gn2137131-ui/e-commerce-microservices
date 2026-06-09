package com.rainbowforest.orderservice.service; // Nhớ check đúng package của bạn

import com.rainbowforest.orderservice.dto.OrderEvent;
import com.fasterxml.jackson.databind.ObjectMapper; // Thư viện biến đổi JSON của Spring Boot
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducerService {

    private static final String TOPIC = "order-events-topic";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate; // Đổi Object thành String

    @Autowired
    private ObjectMapper objectMapper; // Tiêm bộ chuyển đổi JSON tự động vào

    public void sendOrderEvent(OrderEvent event) {
        System.out.println("=======> DANG BAN SU KIEN DAT HANG SANG KAFKA: " + event.getOrderId());
        try {
            // Chuyển đối tượng OrderEvent thành chuỗi chữ JSON thuần túy
            String jsonEvent = objectMapper.writeValueAsString(event);
            
            // Bắn chuỗi JSON sạch này vào đường ống Kafka
            kafkaTemplate.send(TOPIC, jsonEvent);
        } catch (Exception e) {
            System.out.println("❌ Loi convert JSON: " + e.getMessage());
        }
    }
}