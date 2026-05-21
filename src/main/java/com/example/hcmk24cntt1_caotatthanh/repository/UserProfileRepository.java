package com.example.hcmk24cntt1_caotatthanh.repository;

import com.example.hcmk24cntt1_caotatthanh.entity.UserProfile;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    Optional<UserProfile> findByUserId(Long userId);
}
