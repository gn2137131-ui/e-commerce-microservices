package com.rainbowforest.userservice.service;

import com.rainbowforest.userservice.entity.User;
import com.rainbowforest.userservice.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach; // 1. ĐỔI TỪ @Before SANG @BeforeEach
import org.junit.jupiter.api.Test;       // 2. ĐỔI GÓI IMPORT @Test SANG JUPITER
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension; // 3. THƯ VIỆN MOCKITO EXTENSION CHO JUNIT 5
import java.util.ArrayList;
import java.util.List;
import java.util.Optional; // 4. BỔ SUNG OPTIONAL CHO HÀM FINDBYID MỚI

import static org.junit.jupiter.api.Assertions.assertEquals; // 5. ĐỔI SANG ASSERTIONS CỦA JUNIT 5
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // 3. THAY THẾ HOÀN TOÀN CHO @RunWith và @SpringBootTest
public class UserServiceTests {

    private final Long USER_ID = 2L;
    private final String USER_NAME = "test";
    private User user;
    private List<User> userList;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach // 1. CẬP NHẬT ANNOTATION THIẾT LẬP TRƯỚC MỖI BÀI TEST
    public void setUp(){
        user = new User();
        user.setId(USER_ID);
        user.setUserName(USER_NAME);
        userList = new ArrayList<>();
        userList.add(user);
    }

    @Test
    public void get_all_users_test(){
        // given
        when(userRepository.findAll()).thenReturn(userList);

        // when
        List<User> foundUsers = userService.getAllUsers();

        // then
        assertEquals(USER_NAME, foundUsers.get(0).getUserName()); // Đảo vị trí chuẩn: (expected, actual)
        Mockito.verify(userRepository, Mockito.times(1)).findAll();
        Mockito.verifyNoMoreInteractions(userRepository);
    }

    @Test
    public void get_user_by_id_test(){
        // given
        // 6. SỬA ĐỔI: Giả lập trả về Optional.of(user) thay vì thực thể thô để khớp với findById()
        when(userRepository.findById(anyLong())).thenReturn(Optional.of(user));

        // when
        User foundUser = userService.getUserById(USER_ID);

        // then
        assertEquals(USER_NAME, foundUser.getUserName());
        // 6. SỬA ĐỔI: Kiểm tra tương tác dựa trên findById() mới
        Mockito.verify(userRepository, Mockito.times(1)).findById(anyLong());
        Mockito.verifyNoMoreInteractions(userRepository);
    }

    @Test
    public void get_user_by_name_test(){
        // given
        when(userRepository.findByUserName(anyString())).thenReturn(user);

        // when
        User foundUser = userService.getUserByName(USER_NAME);

        // then
        assertEquals(USER_ID, foundUser.getId());
        Mockito.verify(userRepository, Mockito.times(1)).findByUserName(USER_NAME);
        Mockito.verifyNoMoreInteractions(userRepository);
    }
}