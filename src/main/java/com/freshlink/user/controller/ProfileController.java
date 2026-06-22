package com.freshlink.user.controller;

import com.freshlink.user.model.UserProfile;
import com.freshlink.user.service.UserProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class ProfileController {

    private final UserProfileService service;

    public ProfileController(UserProfileService service) {
        this.service = service;
    }

    @GetMapping("/me")
    public UserProfile me(Authentication auth) {
        Long userId = Long.parseLong(auth.getName());
        return service.getProfile(userId);
    }

    @PutMapping("/me")
    public UserProfile update(@RequestBody UserProfile data, Authentication auth) {
        Long userId = Long.parseLong(auth.getName());
        return service.update(userId, data);
    }
}
