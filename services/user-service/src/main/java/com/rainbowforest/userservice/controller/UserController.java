package com.rainbowforest.userservice.controller;

import com.rainbowforest.userservice.entity.User;
import com.rainbowforest.userservice.http.header.HeaderGenerator;
import com.rainbowforest.userservice.service.UserService;
import com.rainbowforest.userservice.service.JwtService; // Import lớp sinh JWT Token
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder; // Import bộ mã hóa mật khẩu
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private HeaderGenerator headerGenerator;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // ==========================================
    // 1. API ĐĂNG KÝ TÀI KHOẢN (MÃ HÓA PASSWORD)
    // ==========================================
    @PostMapping(value = { "/users/register", "/users/registration" })
    public ResponseEntity<?> registerUser(@RequestBody User user, HttpServletRequest request) {
        if (user == null || user.getUserName() == null || user.getUserPassword() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        if (userService.getUserByName(user.getUserName()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Tên đăng nhập đã tồn tại");
        }

        try {
            userService.saveUser(user);
            return new ResponseEntity<User>(
                    user,
                    headerGenerator.getHeadersForSuccessPostMethod(request, user.getId()),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<User>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ==========================================
    // 3. CÁC API TRUY VẤN DỮ LIỆU CŨ (GIỮ NGUYÊN)
    // ==========================================
    @GetMapping(value = "/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        if (!users.isEmpty()) {
            return new ResponseEntity<List<User>>(
                    users,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<List<User>>(headerGenerator.getHeadersForError(), HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/users", params = "name")
    public ResponseEntity<User> getUserByName(@RequestParam("name") String userName) {
        User user = userService.getUserByName(userName);
        if (user != null) {
            return new ResponseEntity<User>(
                    user,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<User>(headerGenerator.getHeadersForError(), HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable("id") Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return new ResponseEntity<User>(
                    user,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<User>(headerGenerator.getHeadersForError(), HttpStatus.NOT_FOUND);
    }

    // ==========================================
    // 2. API ĐĂNG NHẬP TÀI KHOẢN (SINH TOKEN JWT)
    // ==========================================
    @PostMapping(value = "/users/login")
    public ResponseEntity<?> loginUser(@RequestBody User loginRequest) {
        // 1. Kiểm tra đầu vào thô chống NullPointer
        if (loginRequest == null || loginRequest.getUserName() == null || loginRequest.getUserPassword() == null) {
            return new ResponseEntity<>("Vui lòng điền đầy đủ tài khoản và mật khẩu", HttpStatus.BAD_REQUEST);
        }

        // 2. Tìm tài khoản trong cơ sở dữ liệu MySQL theo UserName
        User existUser = userService.getUserByName(loginRequest.getUserName());
        if (existUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Tài khoản không tồn tại trên hệ thống");
        }

        // 3. So khớp mật khẩu thô gửi lên với mật khẩu băm BCrypt trong Database
        // Cú pháp: passwordEncoder.matches(Mật_Khẩu_Thô, Mật_Khẩu_Đã_Mã_Hóa)
        boolean isPasswordMatch = passwordEncoder.matches(loginRequest.getUserPassword(), existUser.getUserPassword());

        if (!isPasswordMatch) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Mật khẩu đăng nhập không chính xác");
        }

        // 4. Nếu mật khẩu trùng khớp hoàn hảo -> Tiến hành sinh mã Token JWT "vé thông
        // hành"
        String userRole = existUser.getRole() != null ? existUser.getRole().getRoleName() : "ROLE_USER";

        // 🔥 SỬA DÒNG NÀY: Truyền đủ 2 tham số (Username và Role) theo đúng yêu cầu của
        // JwtService của bạn
        String jwtToken = jwtService.generateToken(existUser.getUserName(), userRole);

        // 5. Đóng gói Token trả về cho phía Frontend React nhận và lưu trữ
        Map<String, String> loginResponse = new HashMap<>();
        loginResponse.put("token", jwtToken);
        loginResponse.put("username", existUser.getUserName());

        return ResponseEntity.ok(loginResponse);
    }
}