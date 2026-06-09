package com.rainbowforest.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rainbowforest.userservice.entity.UserDetails;

public interface UserDetailsRepository extends JpaRepository<UserDetails, Long> {
    // Không cần bất kỳ dòng code nào ở đây, JpaRepository đã cung cấp sẵn 
    // đầy đủ các hàm: save(), findById(), deleteById(), findAll(),...
}