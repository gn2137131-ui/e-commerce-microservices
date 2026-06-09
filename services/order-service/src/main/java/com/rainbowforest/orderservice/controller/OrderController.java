package com.rainbowforest.orderservice.controller;

import com.rainbowforest.orderservice.domain.Item;
import com.rainbowforest.orderservice.domain.Order;
import com.rainbowforest.orderservice.domain.User;
import com.rainbowforest.orderservice.dto.OrderEvent; // 1. IMPORT THÊM ĐỐI TƯỢNG EVENT VÀO
import com.rainbowforest.orderservice.feignclient.UserClient;
import com.rainbowforest.orderservice.http.header.HeaderGenerator;
import com.rainbowforest.orderservice.service.CartService;
import com.rainbowforest.orderservice.service.OrderService;
import com.rainbowforest.orderservice.service.OrderProducerService; // 2. IMPORT THÊM PRODUCER VÀO
import com.rainbowforest.orderservice.utilities.OrderUtilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class OrderController {

    @Autowired
    private UserClient userClient;

    @Autowired
    private OrderService orderService;

    @Autowired
    private CartService cartService;

    @Autowired
    private HeaderGenerator headerGenerator;

    @Autowired
    private OrderProducerService orderProducerService; // 3. TIÊM BỘ PHÁT EVENT KAFKA VÀO ĐÂY

    @PostMapping(value = "/order/{userId}")
    public ResponseEntity<Order> saveOrder(
            @PathVariable("userId") Long userId,
            @RequestHeader(value = "Cookie") String cartId,
            HttpServletRequest request) {

        List<Item> cart = cartService.getAllItemsFromCart(cartId);
        User user = userClient.getUserById(userId);
        if (cart != null && user != null) {
            Order order = this.createOrder(cart, user);
            try {
                // Lưu đơn hàng vào MySQL Database thành công
                orderService.saveOrder(order);

                // ------------------------------------------------------------
                // 🔥 4. THỰC HIỆN KÍCH HOẠT BẮN EVENT SANG KAFKA NGẦM TẠI ĐÂY
                // ------------------------------------------------------------
                try {
                    OrderEvent event = new OrderEvent(
                            String.valueOf(order.getId()), // Lấy ID vừa sinh tự động trong DB
                            order.getStatus(), // Trạng thái hiện tại: "PAYMENT_EXPECTED"
                            user.getEmail(), // Lấy Email của khách từ User Service qua FeignClient
                            order.getTotal() // Tổng số tiền thanh toán của đơn hàng
                    );
                    orderProducerService.sendOrderEvent(event);
                } catch (Exception e) {
                    System.out.println("❌ Loi ban tin nhan sang Kafka: " + e.getMessage());
                    // Giữ luồng để không làm hỏng trải nghiệm đặt hàng của khách nếu Kafka gặp sự
                    // cố
                }
                // ------------------------------------------------------------

                cartService.deleteCart(cartId);

                return new ResponseEntity<>(
                        order,
                        headerGenerator.getHeadersForSuccessPostMethod(request, order.getId()),
                        HttpStatus.CREATED);
            } catch (Exception ex) {
                ex.printStackTrace();
                return new ResponseEntity<>(
                        headerGenerator.getHeadersForError(),
                        HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        return new ResponseEntity<>(
                headerGenerator.getHeadersForError(),
                HttpStatus.NOT_FOUND);
    }

    private Order createOrder(List<Item> cart, User user) {
        Order order = new Order();
        order.setItems(cart);
        order.setUser(user);
        order.setTotal(OrderUtilities.countTotalPrice(cart));
        order.setOrderedDate(LocalDate.now());
        order.setStatus("PAYMENT_EXPECTED");
        return order;
    }
}