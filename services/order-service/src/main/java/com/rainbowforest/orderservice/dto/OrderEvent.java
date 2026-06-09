package com.rainbowforest.orderservice.dto; // Nhớ check đúng package của bạn nha

import java.io.Serializable;
import java.math.BigDecimal; // Import thêm thư viện BigDecimal

public class OrderEvent implements Serializable {
    private String orderId;
    private String status;
    private String customerEmail;
    private BigDecimal totalAmount; // Đổi từ double sang BigDecimal ở đây

    // Constructor mặc định (Bắt buộc)
    public OrderEvent() {}

    // Constructor đầy đủ tham số (Đã sửa kiểu dữ liệu)
    public OrderEvent(String orderId, String status, String customerEmail, BigDecimal totalAmount) {
        this.orderId = orderId;
        this.status = status;
        this.customerEmail = customerEmail;
        this.totalAmount = totalAmount;
    }

    // Getter và Setter
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
}