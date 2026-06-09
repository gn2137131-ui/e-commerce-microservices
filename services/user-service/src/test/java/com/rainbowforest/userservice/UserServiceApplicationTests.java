package com.rainbowforest.userservice;

import org.junit.jupiter.api.Test; // 1. ĐỔI IMPORT SANG JUPITER CỦA JUNIT 5
import org.springframework.boot.test.context.SpringBootTest;

// 2. XÓA BỎ HOÀN TOÀN DÒNG @RunWith(SpringRunner.class) Ở ĐÂY
@SpringBootTest
public class UserServiceApplicationTests {

    @Test
    public void contextLoads() {
        // Hàm này dùng để kiểm tra xem toàn bộ cấu hình Spring Boot (ApplicationContext) 
        // có nạp lên thành công hay không mà không cần viết logic test cụ thể.
    }

}