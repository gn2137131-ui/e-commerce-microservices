package com.rainbowforest.orderservice.service;

import com.rainbowforest.orderservice.domain.Order;
import com.rainbowforest.orderservice.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach; // 1. ĐỔI TỪ @Before SANG @BeforeEach CỦA JUNIT 5
import org.junit.jupiter.api.Test;       // 2. ĐỔI GÓI IMPORT @Test SANG JUPITER
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension; // 3. THƯ VIỆN MOCKITO EXTENSION CHO JUNIT 5

import static org.junit.jupiter.api.Assertions.assertEquals; // 4. ĐỔI SANG ASSERTIONS CỦA JUNIT 5
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// 5. THAY THẾ HOÀN TOÀN: @RunWith(SpringRunner.class) và @SpringBootTest bằng MockitoExtension gọn nhẹ
@ExtendWith(MockitoExtension.class)
public class OrderServiceTests {

    private final Long ORDER_ID = 1L;
    private final String ORDER_STATUS = "testStatus";
    private Order order;

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    @BeforeEach // 1. CẬP NHẬT ANNOTATION THIẾT LẬP TRƯỚC MỖI BÀI TEST
    public void setUp(){
        order = new Order();
        order.setId(ORDER_ID);
        order.setStatus(ORDER_STATUS);
    }

    @Test
    public void save_order_test(){
        // given
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        // when
        Order created = orderService.saveOrder(order);

        // then
        // 6. CHUẨN HÓA CÚ PHÁP: assertEquals(expected, actual) của JUnit 5
        assertEquals(ORDER_ID, created.getId());
        assertEquals(ORDER_STATUS, created.getStatus());
        
        verify(orderRepository, times(1)).save(any(Order.class));
        verifyNoMoreInteractions(orderRepository);
    }
}