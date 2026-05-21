package com.example.hcmk24cntt1_caotatthanh.service;

import com.example.hcmk24cntt1_caotatthanh.dto.ProfileRequest;
import com.example.hcmk24cntt1_caotatthanh.entity.User;
import com.example.hcmk24cntt1_caotatthanh.entity.UserProfile;
import com.example.hcmk24cntt1_caotatthanh.repository.UserProfileRepository;
import com.example.hcmk24cntt1_caotatthanh.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileService {
    private final UserRepository userRepository;
    private final UserProfileRepository profileRepository;

    public ProfileService(UserRepository userRepository, UserProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    public User getUser(Long userId) {
        return userRepository.findWithProfileById(userId).orElseThrow();
    }

    @Transactional
    public void update(Long userId, ProfileRequest request) {
        User user = userRepository.findById(userId).orElseThrow();
        UserProfile profile = profileRepository.findByUserId(userId).orElseGet(() -> {
            UserProfile p = new UserProfile();
            p.setUser(user);
            return p;
        });
        profile.setFullName(request.getFullName());
        profile.setPhone(request.getPhone());
        profile.setAddress(request.getAddress());
        profile.setAvatar(request.getAvatar());
        profileRepository.save(profile);
    }
}
