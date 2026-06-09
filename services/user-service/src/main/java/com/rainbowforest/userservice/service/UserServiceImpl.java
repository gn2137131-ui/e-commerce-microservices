package com.rainbowforest.userservice.service;

import com.rainbowforest.userservice.entity.User;
import com.rainbowforest.userservice.entity.UserRole;
import com.rainbowforest.userservice.repository.UserRepository;
import com.rainbowforest.userservice.repository.UserRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // Thêm import này
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Inject bộ mã hóa mật khẩu bảo mật vào đây

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null); // Thay thế getOne đã lỗi thời bằng findById chuẩn JPA mới
    }

    @Override
    public User getUserByName(String userName) {
        return userRepository.findByUserName(userName);
    }

    @Override
    public User saveUser(User user) {
        // 1. Kích hoạt tài khoản mặc định
        user.setActive(1);
        
        // 2. Tiến hành mã hóa mật khẩu trước khi ném vào database MySQL
        if (user.getUserPassword() != null) {
            user.setUserPassword(passwordEncoder.encode(user.getUserPassword()));
        }

        // 3. Tìm quyền ROLE_USER trong bảng dữ liệu
        UserRole role = userRoleRepository.findUserRoleByRoleName("ROLE_USER");
        
        // CƠ CHẾ PHÒNG NGỪA: Nếu database trống chưa có ROLE_USER, tự động tạo mới tạo chân đế luôn!
        if (role == null) {
            role = new UserRole();
            role.setRoleName("ROLE_USER");
            role = userRoleRepository.save(role);
        }
        
        user.setRole(role);
        return userRepository.save(user);
    }
}