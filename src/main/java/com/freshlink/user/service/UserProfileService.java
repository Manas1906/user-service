package com.freshlink.user.service;

import com.freshlink.user.model.UserProfile;
import com.freshlink.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserProfileRepository repo;

    public UserProfile getProfile(Long authId) {
        return repo.findByAuthUserId(authId)
                .orElseGet(() -> {
                    UserProfile p = new UserProfile();
                    p.setAuthUserId(authId);
                    return repo.save(p);
                });

    }

    public UserProfile update(Long authId, UserProfile data) {
        UserProfile p = getProfile(authId);
        p.setFullName(data.getFullName());
        p.setPhone(data.getPhone());
        p.setAddress(data.getAddress());
        p.setCity(data.getCity());
        p.setState(data.getState());
        p.setPincode(data.getPincode());
        return repo.save(p);
    }
}
